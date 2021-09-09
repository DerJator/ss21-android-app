package com.example.schuldenmanager.database;

import android.content.Context;
import android.util.Log;

import androidx.room.Room;

import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SupportFactory;

import java.util.ArrayList;
import java.util.Date;

public class DataManager {
    public final static Date NULL_DATE = new Date(0);
    private ArrayList<DebtEntry> data;
    // TODO: Datenbank

    private DebtEntryDAO debtEntryDAO;
    private DateComparator comparator;

    public DataManager(Context context){
        comparator = new DateComparator();
        // get data from Database
        initDatabase(context);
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
        data.add(newDebt);
        sortData();
        new Thread(() -> {
            debtEntryDAO.insert(newDebt);
        }).start();
    }

    public void remove(DebtEntry remDebt){
        data.remove(remDebt);
        new Thread(() -> {
            debtEntryDAO.delete(remDebt);
        }).start();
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
