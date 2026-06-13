package com.jcversa.franimay.ui.screens.downloads

import androidx.lifecycle.ViewModel
import com.jcversa.franimay.domain.repository.DownloadRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DownloadsViewModel @Inject constructor(
    private val repository: DownloadRepository
) : ViewModel() {
    val downloads = repository.getAllDownloads()
}
