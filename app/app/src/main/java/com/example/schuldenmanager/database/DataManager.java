package com.example.schuldenmanager.database;

import android.content.Context;

import androidx.room.Room;

import java.util.ArrayList;
import java.util.Date;

public class DataManager {
    private final ArrayList<DebtEntry> data = new ArrayList<>();
    // TODO: Datenbank

    private DebtEntryDAO debtEntryDAO;

    public DataManager(Context context){
        // get data from Database
        // fake data for testing:
        createFakeData();
        initDatabase(context);
    }

    private void initDatabase(Context context) {
        DebtEntryDatabase db = Room.databaseBuilder(context,
                DebtEntryDatabase.class,
                "debt-entry-database")
                .build();

        debtEntryDAO = db.debtEntryDAO();
    }

    private void createFakeData() {
        DebtEntry de0 = new DebtEntry(100, "aaaaa", new Date(2020,11,1), "Jo");
        DebtEntry de1 = new DebtEntry(100, "bbb", new Date(2020,10,1), "Jo");
        DebtEntry de2 = new DebtEntry(100, "c", new Date(2020,19,1), "Stefan");
        DebtEntry de3 = new DebtEntry(100, "ddddddddddddd", new Date(2020,18,1), "Jo");
        data.add(de0);
        data.add(de1);
        data.add(de2);
        data.add(de3);
    }

    public void add(DebtEntry newDebt){
        data.add(newDebt);
        debtEntryDAO.insert(newDebt);
    }

    public void remove(DebtEntry remDebt){
        data.remove(remDebt);
        debtEntryDAO.delete(remDebt);
    }

    public ArrayList<DebtEntry> getData(){
        return data;
    }

    public ArrayList<DebtEntry> getDataForName(String name){
        return new ArrayList<>(debtEntryDAO.getDataForName(name));
    }
}
