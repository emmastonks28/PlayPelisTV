package com.playpelis.tv

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.playpelis.tv.ui.home.HomeActivity

/**
 * Entry point redirect. SplashActivity is the actual launcher;
 * MainActivity serves as a fallback redirect to HomeActivity.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }
}
