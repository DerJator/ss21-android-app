package com.example.schuldenmanager.database;

import androidx.room.TypeConverter;

import java.util.Date;

// Code from: https://stackoverflow.com/questions/50313525/room-using-date-field

public class DateConverter {

    @TypeConverter
    public static Date toDate(Long dateLong){
        return dateLong == null ? null: new Date(dateLong);
    }

    @TypeConverter
    public static long fromDate(Date date){
        return date == null ? null :date.getTime();
    }
}