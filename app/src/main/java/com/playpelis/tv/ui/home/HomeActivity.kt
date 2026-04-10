package com.playpelis.tv.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.playpelis.tv.R
import com.playpelis.tv.data.local.FavoriteEntity
import com.playpelis.tv.data.model.ContentItem
import com.playpelis.tv.databinding.ActivityHomeBinding
import com.playpelis.tv.ui.detail.DetailActivity
import com.playpelis.tv.ui.search.SearchActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val viewModel: HomeViewModel by viewModels()
    private lateinit var rowAdapter: RowAdapter
    private lateinit var favoritesAdapter: ContentCardAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        // Main rows RecyclerView
        rowAdapter = RowAdapter { item -> openDetail(item) }
        binding.rvRows.apply {
            layoutManager = LinearLayoutManager(this@HomeActivity)
            adapter = rowAdapter
            setHasFixedSize(false)
        }

        // Favorites row
        favoritesAdapter = ContentCardAdapter { item -> openDetail(item) }
        binding.rvFavorites.apply {
            layoutManager = LinearLayoutManager(
                this@HomeActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = favoritesAdapter
        }

        // Search button
        binding.btnSearch.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }

        binding.btnSearch.setOnFocusChangeListener { v, hasFocus ->
            v.isSelected = hasFocus
        }

        // Refresh button / retry
        binding.btnRetry.setOnClickListener {
            viewModel.loadHomeContent()
        }
    }

    private fun observeViewModel() {
        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.isVisible = isLoading
            binding.rvRows.isVisible = !isLoading
        }

        viewModel.errorMessage.observe(this) { error ->
            if (error != null) {
                binding.layoutError.isVisible = true
                binding.tvError.text = error
                Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            } else {
                binding.layoutError.isVisible = false
            }
        }

        viewModel.homeContent.observe(this) { content ->
            val rows = mutableListOf<ContentRow>()

            if (content.trending.isNotEmpty()) {
                rows.add(ContentRow(getString(R.string.row_trending), content.trending))
            }
            if (content.popularMovies.isNotEmpty()) {
                rows.add(ContentRow(getString(R.string.row_popular_movies), content.popularMovies))
            }
            if (content.popularTvShows.isNotEmpty()) {
                rows.add(ContentRow(getString(R.string.row_popular_tv), content.popularTvShows))
            }
            if (content.upcoming.isNotEmpty()) {
                rows.add(ContentRow(getString(R.string.row_upcoming), content.upcoming))
            }
            if (content.topRatedMovies.isNotEmpty()) {
                rows.add(ContentRow(getString(R.string.row_top_rated_movies), content.topRatedMovies))
            }
            if (content.topRatedTv.isNotEmpty()) {
                rows.add(ContentRow(getString(R.string.row_top_rated_tv), content.topRatedTv))
            }

            rowAdapter.submitRows(rows)
        }

        viewModel.favorites.observe(this) { favorites ->
            val hasFavorites = favorites.isNotEmpty()
            binding.sectionFavorites.isVisible = hasFavorites

            if (hasFavorites) {
                val favItems = favorites.take(20).map { fav ->
                    ContentItem(
                        id = fav.id,
                        title = fav.title,
                        posterPath = fav.posterPath,
                        backdropPath = fav.backdropPath,
                        overview = fav.overview,
                        voteAverage = fav.rating,
                        mediaType = fav.type,
                        releaseDate = fav.year
                    )
                }
                favoritesAdapter.submitList(favItems)
            }
        }
    }

    private fun openDetail(item: ContentItem) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_CONTENT_TYPE, item.mediaType)
            putExtra(DetailActivity.EXTRA_CONTENT_ID, item.id)
        }
        startActivity(intent)
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        return when (keyCode) {
            KeyEvent.KEYCODE_SEARCH -> {
                startActivity(Intent(this, SearchActivity::class.java))
                true
            }
            else -> super.onKeyDown(keyCode, event)
        }
    }

    override fun onResume() {
        super.onResume()
        // Ensure focus returns to the first focusable element
        binding.btnSearch.requestFocus()
    }
}
