package com.jcversa.franimay.data.repository

import com.jcversa.franimay.data.local.DownloadDao
import com.jcversa.franimay.data.local.DownloadEntity
import com.jcversa.franimay.domain.repository.DownloadRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class DownloadRepositoryImpl @Inject constructor(
    private val dao: DownloadDao
) : DownloadRepository {
    override fun getAllDownloads(): Flow<List<DownloadEntity>> = dao.getAllDownloads()
    override fun getCompletedDownloads(): Flow<List<DownloadEntity>> = dao.getCompletedDownloads()
    override suspend fun addDownload(download: DownloadEntity) = dao.insertDownload(download)
    override suspend fun updateDownload(download: DownloadEntity) = dao.updateDownload(download)
    override suspend fun deleteDownload(id: String) = dao.deleteDownload(id)
}
