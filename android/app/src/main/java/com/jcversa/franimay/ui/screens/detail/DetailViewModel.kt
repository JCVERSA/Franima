package com.jcversa.franimay.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcversa.franimay.domain.model.Anime
import com.jcversa.franimay.domain.repository.AnimeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: AnimeRepository
) : ViewModel() {

    private val _state = MutableStateFlow<DetailState>(DetailState.Loading)
    val state: StateFlow<DetailState> = _state

    fun loadAnime(slug: String) {
        viewModelScope.launch {
            _state.value = DetailState.Loading
            repository.getAnimeDetail(slug).onSuccess {
                _state.value = DetailState.Success(it)
            }.onFailure {
                _state.value = DetailState.Error(it.message ?: "Unknown error")
            }
        }
    }
}

sealed class DetailState {
    object Loading : DetailState()
    data class Success(val anime: Anime) : DetailState()
    data class Error(val message: String) : DetailState()
}
