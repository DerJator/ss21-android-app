package com.example.schuldenmanager.database;

import java.util.Date;

public class DebtEntry {
    public final int amount;
    public final String reason;
    public final Date date;
    public final String name;

    public DebtEntry(int amount, String reason, Date date, String name){
        this.amount = amount;
        this.date = date;
        this.reason = reason;
        this.name = name;
    }
}
