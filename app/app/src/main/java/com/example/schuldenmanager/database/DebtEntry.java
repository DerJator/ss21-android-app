package com.example.schuldenmanager.database;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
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

    @ColumnInfo(name = "deadline")
    public final Date deadline;

    public DebtEntry(int amount, String reason, Date date, String name, Date deadline){
        this.amount = amount;
        this.date = date;
        this.reason = reason;
        this.name = name;
        this.deadline = deadline;
        uuid = UUID.randomUUID();
    }

    public String toJSON(){
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("amount", amount);
            jsonObject.put("reason", reason);
            jsonObject.put("date", date.toString());
            jsonObject.put("name", name);
            jsonObject.put("deadline", deadline.toString());

        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
        return jsonObject.toString();
    }

    public static DebtEntry fromJSON(String jsonString){
        try {
            JSONObject jsonObject = new JSONObject(jsonString);
            Date date = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy").parse(jsonObject.getString("date"));
            Date deadline = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy").parse(jsonObject.getString("deadline"));
            return new DebtEntry(
                    jsonObject.getInt("amount"),
                    jsonObject.getString("reason"),
                    date,
                    jsonObject.getString("name"),
                    deadline
            );
        } catch (JSONException | ParseException e){
            e.printStackTrace();
            return null;
        }
    }
}
