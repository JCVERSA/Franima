package com.jcversa.franimay.ui.screens.library

import androidx.lifecycle.ViewModel
import com.jcversa.franimay.domain.repository.DownloadRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LibraryViewModel @Inject constructor(
    private val repository: DownloadRepository
) : ViewModel() {
    val completedDownloads = repository.getCompletedDownloads()
}
