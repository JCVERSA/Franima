package com.jcversa.franimay.ui.screens.browse

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcversa.franimay.domain.model.Anime
import com.jcversa.franimay.domain.repository.AnimeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BrowseViewModel @Inject constructor(
    private val repository: AnimeRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query

    private val _results = MutableStateFlow<List<Anime>>(emptyList())
    val results: StateFlow<List<Anime>> = _results

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        _query
            .debounce(500)
            .filter { it.length >= 3 }
            .onEach { performSearch(it) }
            .launchIn(viewModelScope)
    }

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
        if (newQuery.isEmpty()) _results.value = emptyList()
    }

    private fun performSearch(q: String) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.search(q, 1).onSuccess {
                _results.value = it
            }
            _isLoading.value = false
        }
    }
}
