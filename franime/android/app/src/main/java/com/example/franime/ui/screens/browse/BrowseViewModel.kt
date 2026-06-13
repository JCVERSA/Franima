package com.example.franime.ui.screens.browse

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.franime.domain.model.Anime
import com.example.franime.domain.repository.AnimeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class BrowseUiState {
    object Loading : BrowseUiState()
    data class Success(val results: List<Anime>) : BrowseUiState()
    data class Error(val message: String) : BrowseUiState()
}

@HiltViewModel
class BrowseViewModel @Inject constructor(private val repository: AnimeRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<BrowseUiState>(BrowseUiState.Loading)
    val uiState: StateFlow<BrowseUiState> = _uiState
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    init { loadCatalogue() }

    fun onSearchQueryChange(q: String) {
        _searchQuery.value = q
        if (q.isBlank()) loadCatalogue() else search(q)
    }

    private fun loadCatalogue() {
        viewModelScope.launch {
            _uiState.value = BrowseUiState.Loading
            repository.getCatalogue("", "", "popularite", 1).onSuccess { _uiState.value = BrowseUiState.Success(it) }
                .onFailure { _uiState.value = BrowseUiState.Error(it.message ?: "Error") }
        }
    }

    private fun search(q: String) {
        viewModelScope.launch {
            repository.search(q, 1).onSuccess { _uiState.value = BrowseUiState.Success(it) }
        }
    }
}
