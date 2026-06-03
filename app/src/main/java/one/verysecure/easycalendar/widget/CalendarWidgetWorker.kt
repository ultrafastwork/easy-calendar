package one.verysecure.easycalendar.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import java.time.Duration
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import java.util.concurrent.TimeUnit

class CalendarWidgetWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val manager = GlanceAppWidgetManager(applicationContext)
        val widget = CalendarWidget()

        manager.getGlanceIds(CalendarWidget::class.java).forEach { glanceId ->
            widget.update(applicationContext, glanceId)
        }

        return Result.success()
    }

    companion object {
        private const val TIME_UPDATE_WORK = "time_update_work"
        private const val DATE_UPDATE_WORK = "date_update_work"

        fun scheduleTimeUpdates(context: Context) {
            val workRequest = PeriodicWorkRequestBuilder<CalendarWidgetWorker>(
                15, TimeUnit.MINUTES
            ).setConstraints(
                Constraints.Builder()
                    .setRequiresBatteryNotLow(false)
                    .build()
            ).build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                TIME_UPDATE_WORK,
                ExistingPeriodicWorkPolicy.UPDATE,
                workRequest
            )
        }

        fun scheduleDateUpdate(context: Context) {
            val now = LocalDateTime.now()
            val nextMidnight = now.plusDays(1).truncatedTo(ChronoUnit.DAYS)
            val delay = Duration.between(now, nextMidnight).toMinutes()

            val workRequest = PeriodicWorkRequestBuilder<CalendarWidgetWorker>(
                24, TimeUnit.HOURS
            ).setInitialDelay(delay, TimeUnit.MINUTES)
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                DATE_UPDATE_WORK,
                ExistingPeriodicWorkPolicy.UPDATE,
                workRequest
            )
        }

        fun cancelUpdates(context: Context) {
            WorkManager.getInstance(context).cancelUniqueWork(TIME_UPDATE_WORK)
            WorkManager.getInstance(context).cancelUniqueWork(DATE_UPDATE_WORK)
        }
    }
}
