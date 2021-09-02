package com.example.schuldenmanager.debt_overview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.schuldenmanager.Money;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DebtEntry;

public class DebtOverviewViewholder extends RecyclerView.ViewHolder{

    private final TextView debtorNameView, debtAmountView;
    private final View itemView;
    private final Context context;

    public DebtOverviewViewholder(View itemView, Context applicationContext) {
        super(itemView);

        debtorNameView = itemView.findViewById(R.id.debtor_name_textview);
        debtAmountView = itemView.findViewById(R.id.debtor_debt_amount);
        this.itemView = itemView;
        context = applicationContext;
    }

    public void setTextViews(String debtorName, int debtInCents, boolean allEuroValues){
        debtorNameView.setText(debtorName);
        debtAmountView.setText( Money.getMoneyString(debtInCents, true, allEuroValues) );
        debtAmountView.setTextColor(chooseTextColor(debtInCents));
    }

    public void setClickListener(OverviewListListener listener, String name){
        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onListElementClicked(name);
            }
        });
    }


    private int chooseTextColor(int debtInCents){
        if (debtInCents < 0){
            return context.getColor(R.color.red);
        }
        else if (debtInCents > 0){
            return context.getColor(R.color.green);
        }
        else {
            return context.getColor(R.color.gray);
        }
    }


    public interface OverviewListListener {
        void onListElementClicked(String name);
    }
}
