package com.example.schuldenmanager.database;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface DebtEntryDAO {

    @Insert
    void insert(DebtEntry debtEntry);

    @Delete
    void delete(DebtEntry debtEntry);

    @Query("SELECT * FROM debtentries WHERE name = :name")
    List<DebtEntry> getDataForName(String name);

    @Query("SELECT DISTINCT name FROM debtentries")
    List<String> getNameList();

    @Query("SELECT * FROM debtentries")
    List<DebtEntry> getAll();

    @Query("SELECT name, SUM(amount) AS sumOfDebts FROM debtentries GROUP BY name")
    List<NameSumContainer> getNamesAndSums();

}
