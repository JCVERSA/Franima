package com.example.franime.ui.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.franime.domain.model.AnimeDetail
import com.example.franime.domain.repository.AnimeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val anime: AnimeDetail) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}

@HiltViewModel
class DetailViewModel @Inject constructor(private val repository: AnimeRepository, savedStateHandle: SavedStateHandle) : ViewModel() {
    private val slug: String = checkNotNull(savedStateHandle["slug"])
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState
    init { loadDetail() }
    private fun loadDetail() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            repository.getAnimeDetail(slug).onSuccess { _uiState.value = DetailUiState.Success(it) }
                .onFailure { _uiState.value = DetailUiState.Error(it.message ?: "Error") }
        }
    }
}
