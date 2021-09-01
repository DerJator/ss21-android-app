package com.example.schuldenmanager.database;

import android.content.Context;

import androidx.room.Room;

import java.util.ArrayList;

public class DataManager {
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
        DebtEntryDatabase db = Room.databaseBuilder(context,
                DebtEntryDatabase.class,
                "debt-entry-database")
                .allowMainThreadQueries().build();

        debtEntryDAO = db.debtEntryDAO();
        data = new ArrayList<>(debtEntryDAO.getAll());
        sortData();
    }

    public void add(DebtEntry newDebt){
        data.add(newDebt);
        sortData();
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
