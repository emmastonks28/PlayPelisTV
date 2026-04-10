package com.playpelis.tv.ui.player

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.playpelis.tv.databinding.ActivityPlayerBinding

class PlayerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPlayerBinding
    private val mainHandler = Handler(Looper.getMainLooper())

    private var contentTitle: String = ""
    private var contentSubtitle: String = ""
    private var contentId: Int = -1
    private var isTV: Boolean = false
    private var season: Int = 1
    private var episode: Int = 1
    private var currentProviderIndex = 0
    private var playerReady = false          // true después de la primera carga exitosa
    private var mainProviderUrl = ""         // URL del proveedor actual (para distinguir errores)

    companion object {
        const val EXTRA_STREAM_URL    = "stream_url"
        const val EXTRA_TITLE         = "title"
        const val EXTRA_SUBTITLE      = "subtitle"
        const val EXTRA_CONTENT_ID    = "content_id"
        const val EXTRA_ORIGINAL_TITLE = "original_title"
        private const val TAG = "PlayerActivity"

        // Solo bloquear ads/tracking confirmados
        private val BLOCK_DOMAINS = listOf(
            "doubleclick.net", "googlesyndication.com", "googletagmanager.com",
            "adnxs.com", "adsrvr.org", "moatads.com", "amazon-adsystem.com"
        )

        // JS para limpiar la página: elimina overlays, popups y ads sin tocar el video
        private val AD_CLEANUP_JS = """
            (function() {
                // Eliminar iframes de ads (no los del video principal)
                var iframes = document.querySelectorAll('iframe');
                iframes.forEach(function(f) {
                    var src = f.src || '';
                    if (src.indexOf('cloudnestra') === -1 && src.indexOf('vsembed') === -1 &&
                        src.indexOf('vidsrc') === -1) {
                        f.remove();
                    }
                });
                // Eliminar popunders y overlays comunes
                var selectors = [
                    '[id*="overlay"]','[class*="overlay"]',
                    '[id*="popup"]','[class*="popup"]',
                    '[id*="banner"]','[class*="banner"]',
                    '[id*="ad-"]','[class*=" ad "]',
                    '.advertisement','#advertisement',
                    '[class*="advert"]'
                ];
                selectors.forEach(function(sel) {
                    try {
                        document.querySelectorAll(sel).forEach(function(el) {
                            if (!el.querySelector('video')) el.remove();
                        });
                    } catch(e) {}
                });
                // Bloquear window.open (popups)
                window.open = function() { return null; };
            })();
        """.trimIndent()
    }

    private fun buildProviders(): List<String> = if (isTV) listOf(
        "https://vidsrc.to/embed/tv/$contentId/$season/$episode",
        "https://vidsrc.me/embed/tv?tmdb=$contentId&season=$season&episode=$episode",
        "https://multiembed.mov/?video_id=$contentId&tmdb=1&s=$season&e=$episode"
    ) else listOf(
        "https://vidsrc.to/embed/movie/$contentId",
        "https://vidsrc.me/embed/movie?tmdb=$contentId",
        "https://multiembed.mov/?video_id=$contentId&tmdb=1"
    )

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        @Suppress("DEPRECATION")
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        )
        binding = ActivityPlayerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val rawUrl       = intent.getStringExtra(EXTRA_STREAM_URL) ?: ""
        contentTitle     = intent.getStringExtra(EXTRA_TITLE) ?: ""
        contentSubtitle  = intent.getStringExtra(EXTRA_SUBTITLE) ?: ""
        contentId        = intent.getIntExtra(EXTRA_CONTENT_ID, -1)

        isTV    = rawUrl.contains("/tv/") || rawUrl.contains("season=")
        val tvM = Regex("""/(\d+)/(\d+)$""").find(rawUrl)
        season  = tvM?.groupValues?.get(1)?.toIntOrNull() ?: 1
        episode = tvM?.groupValues?.get(2)?.toIntOrNull() ?: 1

        if (contentId == -1) { finish(); return }

        binding.tvPlayerTitle.text    = contentTitle
        binding.tvPlayerSubtitle.text = contentSubtitle
        binding.tvPlayerSubtitle.isVisible = contentSubtitle.isNotEmpty()
        binding.playerView.isVisible  = false  // No usamos ExoPlayer

        setupWebView()
        loadProvider(0)
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun setupWebView() {
        binding.webViewEmbed.apply {
            settings.apply {
                javaScriptEnabled                = true
                domStorageEnabled                = true
                mediaPlaybackRequiresUserGesture = false
                mixedContentMode                 = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                userAgentString                  = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/146.0.0.0 Safari/537.36"
                loadWithOverviewMode             = true
                useWideViewPort                  = true
                builtInZoomControls              = false
                displayZoomControls              = false
                cacheMode                        = WebSettings.LOAD_DEFAULT
                allowFileAccessFromFileURLs      = false
            }

            webChromeClient = object : WebChromeClient() {
                // Soporte fullscreen nativo del video HTML5
                private var customView: View? = null
                override fun onShowCustomView(view: View, callback: CustomViewCallback) {
                    customView = view
                    binding.webViewEmbed.isVisible = false
                    window.decorView.apply {
                        (this as android.view.ViewGroup).addView(view)
                    }
                }
                override fun onHideCustomView() {
                    (window.decorView as android.view.ViewGroup).removeView(customView)
                    customView = null
                    binding.webViewEmbed.isVisible = true
                }
            }

            webViewClient = object : WebViewClient() {
                override fun shouldInterceptRequest(
                    view: WebView?, request: WebResourceRequest?
                ): WebResourceResponse? {
                    val url = request?.url?.toString() ?: return null
                    if (BLOCK_DOMAINS.any { url.contains(it) }) {
                        return WebResourceResponse("text/plain", "utf-8", null)
                    }
                    return null
                }

                override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                    // Solo mostrar loading si es la primera carga (el proveedor principal)
                    if (!playerReady && url == mainProviderUrl) {
                        showLoading("Cargando...")
                    }
                }

                override fun onPageFinished(view: WebView?, url: String?) {
                    Log.i(TAG, "onPageFinished: $url")
                    // Limpiar ads en cada página que carga
                    view?.evaluateJavascript(AD_CLEANUP_JS, null)

                    // Ocultar loading y marcar listo solo la primera vez que carga algo útil
                    if (!playerReady) {
                        playerReady = true
                        hideLoading()
                        // Segunda limpieza 2.5s después
                        mainHandler.postDelayed({
                            view?.evaluateJavascript(AD_CLEANUP_JS, null)
                        }, 2500)
                    }
                }

                override fun onReceivedError(
                    view: WebView?,
                    errorCode: Int,
                    description: String?,
                    failingUrl: String?
                ) {
                    // Solo cambiar de proveedor si falla la URL principal (no subrequests)
                    if (!playerReady && failingUrl == mainProviderUrl) {
                        Log.w(TAG, "Error proveedor $currentProviderIndex ($description) → siguiente")
                        loadProvider(currentProviderIndex + 1)
                    }
                }
            }
        }
    }

    private fun loadProvider(index: Int) {
        val providers = buildProviders()
        if (index >= providers.size) {
            hideLoading()
            showError("No se encontró contenido disponible.")
            return
        }
        currentProviderIndex = index
        playerReady = false
        val url = providers[index]
        mainProviderUrl = url
        Log.i(TAG, "Proveedor [${index + 1}/${providers.size}]: $url")
        showLoading("Proveedor ${index + 1}/${providers.size}...")
        binding.webViewEmbed.isVisible = true
        binding.webViewEmbed.loadUrl(url)
    }

    private fun showLoading(msg: String) {
        binding.loadingLayout.isVisible = true
        binding.tvLoadingMsg.text = msg
        binding.tvError.isVisible = false
    }

    private fun hideLoading() {
        binding.loadingLayout.isVisible = false
    }

    private fun showError(msg: String) {
        binding.loadingLayout.isVisible = false
        binding.tvError.text = msg
        binding.tvError.isVisible = true
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        return when (keyCode) {
            KeyEvent.KEYCODE_BACK -> { confirmExit(); true }
            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER ->
                { binding.webViewEmbed.dispatchKeyEvent(event); true }
            else -> { binding.webViewEmbed.dispatchKeyEvent(event); true }
        }
    }

    private fun confirmExit() {
        AlertDialog.Builder(this, androidx.appcompat.R.style.Theme_AppCompat_Dialog_Alert)
            .setTitle("Salir")
            .setMessage("¿Deseas salir del reproductor?")
            .setPositiveButton("Salir")    { _, _ -> finish() }
            .setNegativeButton("Continuar") { d, _ -> d.dismiss() }
            .show()
    }

    override fun onPause()  { super.onPause();  binding.webViewEmbed.onPause() }
    override fun onResume() { super.onResume(); binding.webViewEmbed.onResume() }

    override fun onDestroy() {
        super.onDestroy()
        mainHandler.removeCallbacksAndMessages(null)
        binding.webViewEmbed.apply { stopLoading(); destroy() }
        window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
    }
}
