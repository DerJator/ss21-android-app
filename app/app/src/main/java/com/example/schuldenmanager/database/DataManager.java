package com.example.schuldenmanager.database;

import java.util.ArrayList;
import java.util.Date;

public class DataManager {
    private ArrayList<DebtEntry> data = new ArrayList<>();
    // TODO: Datenbank

    public DataManager(){
        // get data from Database
        // fake data for testing:
        createFakeData();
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
        // TODO: Datenbank
    }

    public void remove(DebtEntry remDebt){
        data.remove(remDebt);
        // TODO: Datenbank
    }

    public ArrayList<DebtEntry> getData(){
        return data;
    }

    public ArrayList<DebtEntry> getDataForName(String name){
        // TODO
        return data;
    }
}
