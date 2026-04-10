package com.playpelis.tv.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.playpelis.tv.R
import com.playpelis.tv.data.model.Episode
import com.playpelis.tv.data.model.Season
import com.playpelis.tv.databinding.ActivityDetailBinding
import com.playpelis.tv.ui.player.PlayerActivity

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val viewModel: DetailViewModel by viewModels()
    private lateinit var castAdapter: CastAdapter
    private lateinit var episodesAdapter: EpisodesAdapter
    private lateinit var seasonAdapter: SeasonChipAdapter

    private var contentId: Int = -1
    private var contentType: String = "movie"
    private var contentTitle: String = ""
    private var contentOriginalTitle: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        contentId = intent.getIntExtra(EXTRA_CONTENT_ID, -1)
        contentType = intent.getStringExtra(EXTRA_CONTENT_TYPE) ?: "movie"

        if (contentId == -1) {
            finish()
            return
        }

        setupUI()
        observeViewModel()
        viewModel.loadContent(contentId, contentType)
    }

    private fun setupUI() {
        // Cast adapter
        castAdapter = CastAdapter()
        binding.rvCast.apply {
            layoutManager = LinearLayoutManager(
                this@DetailActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = castAdapter
        }

        // Episodes adapter
        episodesAdapter = EpisodesAdapter { episode -> onEpisodeClick(episode) }
        binding.rvEpisodes.apply {
            layoutManager = LinearLayoutManager(
                this@DetailActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = episodesAdapter
        }

        // Season chips adapter
        seasonAdapter = SeasonChipAdapter { season ->
            viewModel.loadSeason(contentId, season.seasonNumber)
        }
        binding.rvSeasons.apply {
            layoutManager = LinearLayoutManager(
                this@DetailActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = seasonAdapter
        }

        // Play button
        binding.btnPlay.setOnClickListener {
            val streamUrl = if (contentType == "tv") {
                // Para series, defaultear a T1E1 si no se seleccionó episodio
                buildStreamUrl(viewModel.selectedSeasonNumber.value ?: 1, 1)
            } else {
                buildStreamUrl()
            }
            startPlayer(
                title = contentTitle,
                subtitle = if (contentType == "tv") "T${viewModel.selectedSeasonNumber.value ?: 1}E1" else "",
                streamUrl = streamUrl
            )
        }
        binding.btnPlay.setOnFocusChangeListener { v, hasFocus -> v.isSelected = hasFocus }

        // Favorite button
        binding.btnFavorite.setOnClickListener {
            viewModel.toggleFavorite()
        }
        binding.btnFavorite.setOnFocusChangeListener { v, hasFocus -> v.isSelected = hasFocus }

        // Back button
        binding.btnBack.setOnClickListener { onBackPressedDispatcher.onBackPressed() }
        binding.btnBack.setOnFocusChangeListener { v, hasFocus -> v.isSelected = hasFocus }
    }

    private fun observeViewModel() {
        viewModel.isLoading.observe(this) { loading ->
            binding.progressBar.isVisible = loading
            binding.contentLayout.isVisible = !loading
        }

        viewModel.errorMessage.observe(this) { error ->
            if (error != null) {
                Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            }
        }

        viewModel.movie.observe(this) { movie ->
            movie ?: return@observe
            contentTitle = movie.title
            contentOriginalTitle = movie.originalTitle

            binding.tvTitle.text = movie.title
            binding.tvYear.text = movie.getReleaseYear()
            binding.tvRating.text = "★ ${movie.getRatingFormatted()}"
            binding.tvOverview.text = movie.overview
            binding.tvTagline.text = movie.tagline ?: ""
            binding.tvTagline.isVisible = !movie.tagline.isNullOrEmpty()

            val genres = movie.genres?.joinToString(" · ") { it.name } ?: ""
            binding.tvGenres.text = genres

            val runtime = movie.runtime
            if (runtime != null && runtime > 0) {
                binding.tvRuntime.text = "${runtime / 60}h ${runtime % 60}m"
                binding.tvRuntime.isVisible = true
            }

            // Backdrop
            Glide.with(this)
                .load(movie.getBackdropUrl("w1280"))
                .placeholder(R.drawable.placeholder_backdrop)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(binding.ivBackdrop)

            // Poster
            Glide.with(this)
                .load(movie.getPosterUrl("w342"))
                .placeholder(R.drawable.placeholder_poster)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(binding.ivPoster)

            // Hide TV-only views
            binding.sectionSeasons.isVisible = false
            binding.sectionEpisodes.isVisible = false

            // Trailers
            val trailer = movie.videos?.results?.firstOrNull { it.isYouTubeTrailer() }
            binding.btnTrailer.isVisible = trailer != null
            binding.btnTrailer.setOnClickListener {
                trailer?.let { openYouTube(it.getYouTubeUrl()) }
            }
        }

        viewModel.tvShow.observe(this) { show ->
            show ?: return@observe
            contentTitle = show.name
            contentOriginalTitle = show.originalName

            binding.tvTitle.text = show.name
            binding.tvYear.text = show.getFirstAirYear()
            binding.tvRating.text = "★ ${show.getRatingFormatted()}"
            binding.tvOverview.text = show.overview
            binding.tvTagline.text = show.tagline ?: ""
            binding.tvTagline.isVisible = !show.tagline.isNullOrEmpty()

            val genres = show.genres?.joinToString(" · ") { it.name } ?: ""
            binding.tvGenres.text = genres

            val seasonsCount = show.numberOfSeasons
            if (seasonsCount != null && seasonsCount > 0) {
                binding.tvRuntime.text = "$seasonsCount temporada${if (seasonsCount > 1) "s" else ""}"
                binding.tvRuntime.isVisible = true
            }

            // Backdrop
            Glide.with(this)
                .load(show.getBackdropUrl("w1280"))
                .placeholder(R.drawable.placeholder_backdrop)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(binding.ivBackdrop)

            // Poster
            Glide.with(this)
                .load(show.getPosterUrl("w342"))
                .placeholder(R.drawable.placeholder_poster)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(binding.ivPoster)

            // Seasons
            val validSeasons = show.seasons?.filter { it.seasonNumber > 0 } ?: emptyList()
            if (validSeasons.isNotEmpty()) {
                binding.sectionSeasons.isVisible = true
                seasonAdapter.submitList(validSeasons)
            }
            binding.sectionEpisodes.isVisible = true

            // Trailers
            val trailer = show.videos?.results?.firstOrNull { it.isYouTubeTrailer() }
            binding.btnTrailer.isVisible = trailer != null
            binding.btnTrailer.setOnClickListener {
                trailer?.let { openYouTube(it.getYouTubeUrl()) }
            }
        }

        viewModel.cast.observe(this) { cast ->
            binding.sectionCast.isVisible = cast.isNotEmpty()
            castAdapter.submitList(cast)
        }

        viewModel.episodes.observe(this) { episodes ->
            episodesAdapter.submitList(episodes)
        }

        viewModel.isFavorite.observe(this) { isFav ->
            binding.btnFavorite.text = if (isFav) {
                getString(R.string.btn_remove_favorite)
            } else {
                getString(R.string.btn_add_favorite)
            }
        }

        viewModel.selectedSeasonNumber.observe(this) { season ->
            binding.tvCurrentSeason.text = "Temporada $season"
        }
    }

    private fun onEpisodeClick(episode: Episode) {
        startPlayer(
            title = contentTitle,
            subtitle = "T${episode.seasonNumber}E${episode.episodeNumber} - ${episode.name}",
            streamUrl = buildStreamUrl(episode.seasonNumber, episode.episodeNumber)
        )
    }

    private fun startPlayer(title: String, subtitle: String, streamUrl: String) {
        val intent = Intent(this, PlayerActivity::class.java).apply {
            putExtra(PlayerActivity.EXTRA_STREAM_URL, streamUrl)
            putExtra(PlayerActivity.EXTRA_TITLE, title)
            putExtra(PlayerActivity.EXTRA_SUBTITLE, subtitle)
            putExtra(PlayerActivity.EXTRA_CONTENT_ID, contentId)
            putExtra(PlayerActivity.EXTRA_ORIGINAL_TITLE, contentOriginalTitle)
        }
        startActivity(intent)
    }

    private fun buildStreamUrl(season: Int? = null, episode: Int? = null): String {
        return if (contentType == "tv" && season != null && episode != null) {
            "https://vidsrc.to/embed/tv/$contentId/$season/$episode"
        } else {
            "https://vidsrc.to/embed/movie/$contentId"
        }
    }

    private fun openYouTube(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (e: Exception) {
            Toast.makeText(this, "No se puede abrir YouTube", Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        const val EXTRA_CONTENT_TYPE = "content_type"
        const val EXTRA_CONTENT_ID = "content_id"
    }
}
