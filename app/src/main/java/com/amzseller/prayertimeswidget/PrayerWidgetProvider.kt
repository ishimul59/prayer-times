package com.amzseller.prayertimeswidget

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.widget.RemoteViews

class PrayerWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: android.content.Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        val thisWidget = ComponentName(context, PrayerWidgetProvider::class.java)
        
        val allWidgetIds = appWidgetManager.getAppWidgetIds(thisWidget)

        for (widgetId in allWidgetIds) {
            val remoteViews = RemoteViews(context.packageName, R.layout.widget_prayertimes)
            appWidgetManager.updateAppWidget(widgetId, remoteViews)
        }
    }
}
