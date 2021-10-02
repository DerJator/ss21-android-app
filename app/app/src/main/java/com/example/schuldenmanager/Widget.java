package com.example.schuldenmanager;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.util.Log;
import android.widget.RemoteViews;

import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.database.DebtEntry;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 * Implementation of App Widget functionality.
 */
public class Widget extends AppWidgetProvider {

    private final static DataManager dataManager = MainActivity.dataManager;

    static void updateAppWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {
        //Log.d("Widget", "updateAppWidget()");
        //Funktioniert leider nicht wenn man es auslagert um den Code nicht doppelt zu haben
        //WidgetUpdater widgetUpdater = new WidgetUpdater(context);

        // Construct the RemoteViews object
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget);

        // ClickListener for add button
        Intent intent = new Intent(context, MainActivity.class);
        intent.putExtra(MainActivity.SCREEN_KEY, 0);
        intent.setAction("foo");
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, 0);
        views.setOnClickPendingIntent(R.id.widget_add_btn, pendingIntent);
        // get latest deadline
        ArrayList<DebtEntry> entries = dataManager.getData();

        //widgetUpdater.updateWidget(entries);

        DebtEntry latest_deadline_entry = null;
        for(DebtEntry entry : entries){
            if(latest_deadline_entry == null){
                latest_deadline_entry = entry;
            } else if ((latest_deadline_entry.deadline.after(entry.deadline) && entry.deadline.compareTo(DataManager.NULL_DATE) != 0)
                    || latest_deadline_entry.deadline.compareTo(DataManager.NULL_DATE) == 0){
                latest_deadline_entry = entry;
            }
        }

        if((latest_deadline_entry != null) && (latest_deadline_entry.deadline.compareTo(DataManager.NULL_DATE) != 0)){
            Log.d("amount: ", "" + latest_deadline_entry.amount);
            views.setTextViewText(R.id.widget_reason, latest_deadline_entry.reason);
            views.setTextViewText(R.id.widget_amount, Money.getMoneyString(latest_deadline_entry.amount, false, false));
            if(latest_deadline_entry.amount > 0){
                views.setTextColor(R.id.widget_amount, context.getColor(R.color.green));
            }else{
                views.setTextColor(R.id.widget_amount, context.getColor(R.color.red));
            }
            views.setTextViewText(R.id.widget_name, latest_deadline_entry.name);
            DateFormat dateFormat = new SimpleDateFormat( context.getString(R.string.date_format) );
            views.setTextViewText(R.id.widget_latest_deadline, context.getString(R.string.latest_deadline) + " " + dateFormat.format(latest_deadline_entry.deadline));
        }else{
            views.setTextViewText(R.id.widget_latest_deadline, "");
            views.setTextViewText(R.id.widget_amount, "");
            views.setTextViewText(R.id.widget_reason, "");
            views.setTextViewText(R.id.widget_name, "Keine Schuld fällig");
        }

        // Instruct the widget manager to update the widget
        appWidgetManager.updateAppWidget(appWidgetId, views);
    }

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        // There may be multiple widgets active, so update all of them
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId);
        }
    }
}