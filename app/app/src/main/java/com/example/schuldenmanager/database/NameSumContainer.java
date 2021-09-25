package com.example.schuldenmanager.database;

import android.os.Parcel;
import android.os.Parcelable;

import java.io.Serializable;
import java.util.jar.Attributes;

public class NameSumContainer implements Parcelable {
    public String name;
    public int sumOfDebts;


    public NameSumContainer() {
    }
    public NameSumContainer(Parcel in) {
        name = in.readString();
        sumOfDebts = in.readInt();
    }

    public static final Creator<NameSumContainer> CREATOR = new Creator<NameSumContainer>() {
        @Override
        public NameSumContainer createFromParcel(Parcel in) {
            return new NameSumContainer(in);
        }

        @Override
        public NameSumContainer[] newArray(int size) {
            return new NameSumContainer[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeInt(sumOfDebts);
    }
}
