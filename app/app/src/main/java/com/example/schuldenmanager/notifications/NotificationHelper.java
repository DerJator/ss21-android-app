package com.example.schuldenmanager.notifications;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.provider.Settings;
import android.util.Log;

import androidx.core.app.NotificationCompat;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.Money;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.database.DebtEntry;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

class NotificationHelper {

    private Context mContext;
    private static final String NOTIFICATION_CHANNEL_ID = "10001";
    private final static DataManager dataManager = MainActivity.dataManager;

    NotificationHelper(Context context) {
        mContext = context;
    }

    public void sendNotifications(){
        ArrayList<DebtEntry> dueEntries = getDueEntries();
        int counter = 0;
        for(DebtEntry entry : dueEntries){
            createNotification(NOTIFICATION_CHANNEL_ID + counter, entry, counter);
            counter++;
        }
    }

    private void createNotification(String channelID, DebtEntry entry, int counter) {
        Intent intent = new Intent(mContext , MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        PendingIntent resultPendingIntent = PendingIntent.getActivity(mContext,
                100 /* Request code */, intent,
                PendingIntent.FLAG_UPDATE_CURRENT);

        NotificationCompat.Builder mBuilder = new NotificationCompat.Builder(mContext, channelID);
        mBuilder.setSmallIcon(R.mipmap.app_icon_foreground);
        mBuilder.setContentTitle("Schulden fällig")
                .setContentText(entry.name + ": " + Money.getMoneyString(entry.amount, true,
                        true) + ", " + entry.reason)
                .setAutoCancel(true)
                .setSound(Settings.System.DEFAULT_NOTIFICATION_URI)
                .setContentIntent(resultPendingIntent);

        NotificationManager mNotificationManager = (NotificationManager) mContext.getSystemService(Context.NOTIFICATION_SERVICE);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel notificationChannel = new NotificationChannel(channelID, "NOTIFICATION_CHANNEL_NAME", importance);
            notificationChannel.enableLights(true);
            notificationChannel.setLightColor(Color.RED);
            notificationChannel.enableVibration(true);
            notificationChannel.setVibrationPattern(new long[]{100, 200, 300, 400, 500, 400, 300, 200, 400});
            assert mNotificationManager != null;
            mBuilder.setChannelId(channelID);
            mNotificationManager.createNotificationChannel(notificationChannel);
        }
        assert mNotificationManager != null;
        mNotificationManager.notify(100+counter /* Request Code */, mBuilder.build());
    }

    private ArrayList<DebtEntry> getDueEntries(){
        Date currentTime = Calendar.getInstance().getTime();
        currentTime.setHours(23);
        currentTime.setMinutes(59);
        currentTime.setSeconds(59);
        ArrayList<DebtEntry> entries = dataManager.getData();
        ArrayList<DebtEntry> dueEntries = new ArrayList<>();
        for(DebtEntry entry : entries){
            if(entry.deadline.compareTo(currentTime) <= 0){
                dueEntries.add(entry);
            }
        }
        return dueEntries;
    }
}
