package com.example.schuldenmanager.database;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface DebtEntryDAO {

    @Insert
    void insertDebtEntry(DebtEntry debtEntry);

    @Delete
    void delete(DebtEntry debtEntry);

    @Query("SELECT * FROM debtentry WHERE name = :name")
    List<DebtEntry> getDataForName(String name);
}
