package com.playpelis.tv.ui.search

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.recyclerview.widget.GridLayoutManager
import com.playpelis.tv.data.model.ContentItem
import com.playpelis.tv.databinding.ActivitySearchBinding
import com.playpelis.tv.ui.detail.DetailActivity

class SearchActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchBinding
    private val viewModel: SearchViewModel by viewModels()
    private lateinit var searchAdapter: SearchResultAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        searchAdapter = SearchResultAdapter { item -> openDetail(item) }

        binding.rvSearchResults.apply {
            layoutManager = GridLayoutManager(this@SearchActivity, 3)
            adapter = searchAdapter
        }

        // Search input
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s?.toString() ?: ""
                if (query.length >= 2) {
                    viewModel.searchDebounced(query)
                } else if (query.isEmpty()) {
                    viewModel.clearResults()
                }
            }
        })

        binding.etSearch.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = binding.etSearch.text?.toString() ?: ""
                if (query.length >= 2) viewModel.search(query)
                true
            } else false
        }

        binding.etSearch.setOnKeyListener { _, keyCode, event ->
            if (event.action == KeyEvent.ACTION_DOWN && keyCode == KeyEvent.KEYCODE_DPAD_DOWN) {
                if (searchAdapter.itemCount > 0) {
                    binding.rvSearchResults.requestFocus()
                    binding.rvSearchResults.getChildAt(0)?.requestFocus()
                }
                true
            } else false
        }

        binding.btnSearchBack.setOnClickListener { onBackPressedDispatcher.onBackPressed() }
        binding.btnSearchBack.setOnFocusChangeListener { v, hasFocus -> v.isSelected = hasFocus }

        // Request focus on search field
        binding.etSearch.requestFocus()
    }

    private fun observeViewModel() {
        viewModel.isLoading.observe(this) { loading ->
            binding.progressBarSearch.isVisible = loading
        }

        viewModel.results.observe(this) { results ->
            searchAdapter.submitList(results)
            binding.rvSearchResults.isVisible = results.isNotEmpty()
            binding.tvSearchHint.isVisible = results.isEmpty() && !viewModel.isLoading.value!!
        }

        viewModel.isEmpty.observe(this) { isEmpty ->
            binding.tvNoResults.isVisible = isEmpty
        }

        viewModel.errorMessage.observe(this) { error ->
            binding.tvSearchError.isVisible = error != null
            binding.tvSearchError.text = error ?: ""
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
        if (keyCode == KeyEvent.KEYCODE_DPAD_UP) {
            if (binding.rvSearchResults.isFocused || binding.rvSearchResults.hasFocus()) {
                binding.etSearch.requestFocus()
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }
}
