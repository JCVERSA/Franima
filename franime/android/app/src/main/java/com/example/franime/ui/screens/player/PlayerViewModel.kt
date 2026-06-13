package com.example.franime.ui.screens.player

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.franime.domain.model.EpisodeSource
import com.example.franime.domain.repository.AnimeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class PlayerUiState {
    object Loading : PlayerUiState()
    data class Success(val sources: List<EpisodeSource>) : PlayerUiState()
    data class Error(val message: String) : PlayerUiState()
}

@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val repository: AnimeRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val slug: String = checkNotNull(savedStateHandle["slug"])
    val season: Int = checkNotNull(savedStateHandle["season"])
    val episode: Int = checkNotNull(savedStateHandle["episode"])
    val lang: String = checkNotNull(savedStateHandle["lang"])

    private val _uiState = MutableStateFlow<PlayerUiState>(PlayerUiState.Loading)
    val uiState: StateFlow<PlayerUiState> = _uiState.asStateFlow()

    init {
        loadSources()
    }

    private fun loadSources() {
        viewModelScope.launch {
            _uiState.value = PlayerUiState.Loading
            repository.getEpisodeSources(slug, season, episode, lang)
                .onSuccess { sources ->
                    _uiState.value = PlayerUiState.Success(sources)
                }
                .onFailure { error ->
                    _uiState.value = PlayerUiState.Error(error.message ?: "Erreur")
                }
        }
    }
}
