package com.example.schuldenmanager.database;

import java.util.Comparator;

public class DateComparator implements Comparator<DebtEntry> {
    @Override
    public int compare(DebtEntry o1, DebtEntry o2) {
        int val = o1.date.compareTo( o2.date );
        return val;
    }
}
