package com.example.schuldenmanager.database;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.google.android.material.button.MaterialButton;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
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

    @Ignore
    public static final DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public DebtEntry(int amount, String reason, Date date, String name, Date deadline){
        this.amount = amount;
        this.date = date;
        this.reason = reason;
        this.name = name;
        this.deadline = deadline;
        uuid = UUID.randomUUID();
    }

    @Ignore
    public String toJSON(){
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("amount", amount);
            jsonObject.put("reason", reason);
            jsonObject.put("date", dateFormat.format(date));
            jsonObject.put("name", name);
            jsonObject.put("deadline", dateFormat.format(deadline));

        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
        return jsonObject.toString();
    }

    @Ignore
    public static DebtEntry fromJSON(String jsonString){
        try {
            JSONObject jsonObject = new JSONObject(jsonString);
            Date date = dateFormat.parse(jsonObject.getString("date"));
            Date deadline = dateFormat.parse(jsonObject.getString("deadline"));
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
