package com.jcversa.franimay.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcversa.franimay.domain.model.Anime
import com.jcversa.franimay.domain.model.Episode
import com.jcversa.franimay.domain.repository.AnimeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: AnimeRepository
) : ViewModel() {

    private val _state = MutableStateFlow<HomeState>(HomeState.Loading)
    val state: StateFlow<HomeState> = _state

    init {
        loadHome()
    }

    fun loadHome() {
        viewModelScope.launch {
            _state.value = HomeState.Loading
            repository.getHome().onSuccess { data ->
                _state.value = HomeState.Success(
                    featured = data["featured"] as? List<Anime> ?: emptyList(),
                    lastEpisodes = data["last_episodes"] as? List<Episode> ?: emptyList(),
                    mostLiked = data["most_liked"] as? List<Anime> ?: emptyList(),
                    lastAdded = data["last_added"] as? List<Anime> ?: emptyList(),
                    thisSeason = data["this_season"] as? List<Anime> ?: emptyList()
                )
            }.onFailure {
                _state.value = HomeState.Error(it.message ?: "Unknown error")
            }
        }
    }
}

sealed class HomeState {
    object Loading : HomeState()
    data class Success(
        val featured: List<Anime>,
        val lastEpisodes: List<Episode>,
        val mostLiked: List<Anime>,
        val lastAdded: List<Anime>,
        val thisSeason: List<Anime>
    ) : HomeState()
    data class Error(val message: String) : HomeState()
}
