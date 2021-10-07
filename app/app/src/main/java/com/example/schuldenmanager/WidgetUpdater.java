package com.example.schuldenmanager;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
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

public class WidgetUpdater {

    private Context mContext;

    public WidgetUpdater(Context context){
        mContext = context;
    }
    public void updateWidget(ArrayList<DebtEntry> entries){
        Log.d("WidgetUpdater", "updateWidget");
        AppWidgetManager manager = AppWidgetManager.getInstance(mContext);
        ComponentName widgetName = new ComponentName(mContext, Widget.class);
        RemoteViews views = new RemoteViews(mContext.getPackageName(), R.layout.widget);

        DebtEntry latest_deadline_entry = null;
        for(DebtEntry entry : entries){
            if(latest_deadline_entry == null){
                latest_deadline_entry = entry;
            } else if ((latest_deadline_entry.deadline.after(entry.deadline) && entry.deadline.compareTo(DataManager.NULL_DATE) != 0)
                    || latest_deadline_entry.deadline.compareTo(DataManager.NULL_DATE) == 0){
                latest_deadline_entry = entry;
            }
        }
        // Log.d("WidgetUpdater", "latest_deadline.deadline: " + latest_deadline_entry.deadline);
        if((latest_deadline_entry != null) && (latest_deadline_entry.deadline.compareTo(DataManager.NULL_DATE) != 0)){
            Log.d("amount: ", "" + latest_deadline_entry.amount);
            views.setTextViewText(R.id.widget_reason, latest_deadline_entry.reason);
            views.setTextViewText(R.id.widget_amount, Money.getMoneyString(latest_deadline_entry.amount, false, false));
            if(latest_deadline_entry.amount > 0){
                views.setTextColor(R.id.widget_amount, mContext.getColor(R.color.green));
            }else{
                views.setTextColor(R.id.widget_amount, mContext.getColor(R.color.red));
            }
            views.setTextViewText(R.id.widget_name, latest_deadline_entry.name);
            DateFormat dateFormat = new SimpleDateFormat( mContext.getString(R.string.date_format) );
            views.setTextViewText(R.id.widget_latest_deadline, mContext.getString(R.string.latest_deadline) + " " + dateFormat.format(latest_deadline_entry.deadline));
        }else{
            views.setTextViewText(R.id.widget_latest_deadline, "");
            views.setTextViewText(R.id.widget_amount, "");
            views.setTextViewText(R.id.widget_reason, "");
            views.setTextViewText(R.id.widget_name, "Keine Schuld fällig");
        }

        manager.updateAppWidget(widgetName, views);
    }
}