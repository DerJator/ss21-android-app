package com.example.schuldenmanager.database;

import android.content.Context;
import android.util.Log;

import androidx.room.Room;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.WidgetUpdater;

import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SupportFactory;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DataManager {
    public final static Date NULL_DATE = new Date(0);
    private ArrayList<DebtEntry> data;

    private DebtEntryDAO debtEntryDAO;
    private final DateComparator dateComparator;
    private final DeadlineComparator deadlineComparator;
    private Context mContext;

    private WidgetUpdater widgetUpdater;

    public DataManager(Context context){
        dateComparator = new DateComparator();
        deadlineComparator = new DeadlineComparator();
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
        data.sort(deadlineComparator);
        int nullCounter = 0;
        for( DebtEntry debt : data) {
            if( debt.deadline.compareTo(NULL_DATE) == 0 ){ nullCounter++; }
        }

        if(nullCounter > 0) {
            ArrayList<DebtEntry> nullDeadlineDebts = new ArrayList<>(data.subList(0, nullCounter));
            for (DebtEntry debt : nullDeadlineDebts) {
                data.remove(debt);
            }
            nullDeadlineDebts.sort(dateComparator);
            data.sort(dateComparator);
            data.addAll( nullDeadlineDebts );
        } else {
            data.sort(dateComparator);
        }
    }
}