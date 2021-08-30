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
    public UUID uuid;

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


    //Convert integer amount in cent into String representing common syntax for money values
    public static String getMoneyString( int amount, boolean withSign ){
        String sign = "", zeroBuffer = "", decimalBuffer = "", centString = "";
        if(amount > 0) {
            sign = "+";
        } else if(amount < 0) {
            sign = "-";
            amount *= -1;
        }
        int euros = amount / 100, cents = amount % 100;
        if( cents == 0 ){
            zeroBuffer = "0";
        } else if( cents < 10 ){
            decimalBuffer = "0";
        }
        centString = decimalBuffer + String.valueOf(cents) + zeroBuffer;
        if(withSign) {
            return String.format("%s%d,%s€", sign, euros, centString);
        } else {
            return String.format("%d,%s€", euros, centString);
        }
    }
}
