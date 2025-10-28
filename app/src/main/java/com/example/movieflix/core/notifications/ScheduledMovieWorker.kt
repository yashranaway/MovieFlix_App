package com.example.movieflix.core.notifications

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ScheduledMovieWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            val movieId = inputData.getInt(KEY_MOVIE_ID, -1)
            val movieTitle = inputData.getString(KEY_MOVIE_TITLE) ?: "Movie"
            val movieOverview = inputData.getString(KEY_MOVIE_OVERVIEW)

            if (movieId == -1) {
                return@withContext Result.failure()
            }

            // Show notification
            NotificationHelper.showScheduledMovieNotification(
                context,
                movieId,
                movieTitle,
                movieOverview
            )

            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure()
        }
    }

    companion object {
        const val KEY_MOVIE_ID = "movie_id"
        const val KEY_MOVIE_TITLE = "movie_title"
        const val KEY_MOVIE_OVERVIEW = "movie_overview"
        const val WORK_NAME_PREFIX = "scheduled_movie_"
    }
}
