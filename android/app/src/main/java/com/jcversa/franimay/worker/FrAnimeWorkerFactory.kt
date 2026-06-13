package com.jcversa.franimay.worker

import android.content.Context
import androidx.work.ListenableWorker
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import com.jcversa.franimay.data.local.DownloadDao
import okhttp3.OkHttpClient
import javax.inject.Inject

class FrAnimeWorkerFactory @Inject constructor(
    private val downloadDao: DownloadDao,
    private val okHttpClient: OkHttpClient
) : WorkerFactory() {
    override fun createWorker(
        appContext: Context,
        workerClassName: String,
        workerParameters: WorkerParameters
    ): ListenableWorker? {
        return when (workerClassName) {
            DownloadWorker::class.java.name ->
                DownloadWorker(appContext, workerParameters, downloadDao, okHttpClient)
            else -> null
        }
    }
}
