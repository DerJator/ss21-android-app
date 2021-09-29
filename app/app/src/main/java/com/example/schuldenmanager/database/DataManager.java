package com.example.schuldenmanager.database;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import androidx.room.Room;

import com.example.schuldenmanager.Widget;
import com.example.schuldenmanager.WidgetUpdater;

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

    private WidgetUpdater widgetUpdater;

    public DataManager(Context context){
        comparator = new DateComparator();
        // get data from Database
        initDatabase(context);
        mContext = context;
        widgetUpdater = new WidgetUpdater(mContext);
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
        widgetUpdater.updateWidget(getData());
    }

    public void remove(DebtEntry remDebt){
        new Thread(() -> {
            debtEntryDAO.delete(remDebt);
        }).start();
        data.remove(remDebt);
        widgetUpdater.updateWidget(getData());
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
}