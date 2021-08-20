package com.example.schuldenmanager.database;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Date;
import java.util.UUID;

@Entity(tableName = "debtentries")
public class DebtEntry {

    @NonNull
    @PrimaryKey
    public final UUID uuid;

    @ColumnInfo(name = "amount")
    public final int amount;

    @ColumnInfo(name = "reason")
    public final String reason;

    @ColumnInfo(name = "date")
    public final Date date;

    @ColumnInfo(name = "name")
    public final String name;

    public DebtEntry(int amount, String reason, Date date, String name){
        this.amount = amount;
        this.date = date;
        this.reason = reason;
        this.name = name;
        uuid = UUID.randomUUID();
    }
}
