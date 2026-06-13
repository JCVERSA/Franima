package com.example.franime.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "downloads")
data class DownloadEntity(
    @PrimaryKey val id: String,
    val animeSlug: String,
    val animeTitle: String,
    val season: Int,
    val episode: Int,
    val quality: String,
    val filePath: String,
    val status: Int,
    val progress: Float,
    val totalSize: Long,
    val downloadDate: Long
)

@Entity(tableName = "playback_history")
data class PlaybackHistoryEntity(
    @PrimaryKey val animeSlug: String,
    val episodeId: String,
    val position: Long,
    val duration: Long,
    val lastUpdated: Long
)

@Dao
interface AnimeDao {
    @Query("SELECT * FROM downloads")
    fun getAllDownloads(): Flow<List<DownloadEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDownload(download: DownloadEntity)

    @Update
    suspend fun updateDownload(download: DownloadEntity)

    @Delete
    suspend fun deleteDownload(download: DownloadEntity)

    @Query("SELECT * FROM playback_history WHERE animeSlug = :slug")
    suspend fun getPlaybackHistory(slug: String): PlaybackHistoryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePlaybackPosition(history: PlaybackHistoryEntity)
}

@Database(entities = [DownloadEntity::class, PlaybackHistoryEntity::class], version = 1)
abstract class AnimeDatabase : RoomDatabase() {
    abstract fun animeDao(): AnimeDao
}
