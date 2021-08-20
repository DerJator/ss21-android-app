package com.example.schuldenmanager.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

@Database(entities = {DebtEntry.class}, version = 1)
@TypeConverters({DateConverter.class, UUIDConverter.class})
public abstract class DebtEntryDatabase extends RoomDatabase {
    public abstract DebtEntryDAO debtEntryDAO();
}
