package one.verysecure.easycalendar.widget

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver

class CalendarWidgetReceiver : GlanceAppWidgetReceiver() {

    override val glanceAppWidget: GlanceAppWidget = CalendarWidget()

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        CalendarWidgetWorker.scheduleTimeUpdates(context)
        CalendarWidgetWorker.scheduleDateUpdate(context)
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        CalendarWidgetWorker.cancelUpdates(context)
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        CalendarWidgetWorker.scheduleTimeUpdates(context)
        CalendarWidgetWorker.scheduleDateUpdate(context)
    }
}
