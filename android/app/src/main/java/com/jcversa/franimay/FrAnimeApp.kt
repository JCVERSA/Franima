package com.jcversa.franimay

import android.app.Application
import androidx.work.Configuration
import com.jcversa.franimay.worker.FrAnimeWorkerFactory
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class FrAnimeApp : Application(), Configuration.Provider {

    @Inject lateinit var workerFactory: FrAnimeWorkerFactory

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()
}
