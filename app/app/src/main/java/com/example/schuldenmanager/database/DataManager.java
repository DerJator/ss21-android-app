package com.example.schuldenmanager.database;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import androidx.room.Room;

import com.example.schuldenmanager.Widget;

import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SupportFactory;

import java.util.ArrayList;
import java.util.Date;

public class DataManager {
    public final static Date NULL_DATE = new Date(0);
    private ArrayList<DebtEntry> data;

    private DebtEntryDAO debtEntryDAO;
    private DateComparator comparator;
    private Context mContext;

    public DataManager(Context context){
        comparator = new DateComparator();
        // get data from Database
        initDatabase(context);
        mContext = context;
    }

    private void initDatabase(Context context) {
        // creates a encrypted database
        SupportFactory supportFactory = new SupportFactory(
                SQLiteDatabase.getBytes("XHierWäreDasPasswortX".toCharArray())
        );
        DebtEntryDatabase db = Room.databaseBuilder(context,
                DebtEntryDatabase.class,
                "debt-entry-database")
                .allowMainThreadQueries()
                .openHelperFactory(supportFactory)
                .build();

        debtEntryDAO = db.debtEntryDAO();
        data = new ArrayList<>(debtEntryDAO.getAll());
        sortData();
    }

    public void add(DebtEntry newDebt){
        new Thread(() -> {
            debtEntryDAO.insert(newDebt);
        }).start();
        data.add(newDebt);
        sortData();
        updateWidget();
    }

    public void remove(DebtEntry remDebt){
        new Thread(() -> {
            debtEntryDAO.delete(remDebt);
        }).start();
        data.remove(remDebt);
        updateWidget();
    }

    public ArrayList<DebtEntry> getData(){
        return data;
    }

    public ArrayList<DebtEntry> getDataForName(String name){
        return new ArrayList<>(debtEntryDAO.getDataForName(name));
    }

    public ArrayList<String> getNames(){
        return new ArrayList<>(debtEntryDAO.getNameList());
    }

    public ArrayList<NameSumContainer> getNamesAndSumsOfDebts(){
        return new ArrayList<>(debtEntryDAO.getNamesAndSums());
    }

    public void sortData(){
        data.sort( comparator );
    }

    private void updateWidget(){
        Log.d("Database", "updateWidget()");
        Intent intent = new Intent(mContext, Widget.class);
        intent.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
        // Use an array and EXTRA_APPWIDGET_IDS instead of AppWidgetManager.EXTRA_APPWIDGET_ID,
        // since it seems the onUpdate() is only fired on that:
        int[] ids = AppWidgetManager.getInstance(mContext).getAppWidgetIds(new ComponentName(mContext, Widget.class));
        intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids);
        mContext.sendBroadcast(intent);
    }
}