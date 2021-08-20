package com.example.schuldenmanager.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {DebtEntry.class}, version = 1)
public abstract class DebtEntryDatabase extends RoomDatabase {
    public abstract DebtEntryDAO debtEntryDAO();
}
