package com.example.schuldenmanager.database;

import java.util.Comparator;

public class DeadlineComparator implements Comparator<DebtEntry> {
    @Override
    public int compare(DebtEntry o1, DebtEntry o2) {
        return o1.deadline.compareTo( o2.deadline );
    }
}
