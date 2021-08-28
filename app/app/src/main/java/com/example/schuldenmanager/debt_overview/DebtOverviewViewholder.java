package com.example.schuldenmanager.debt_overview;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.schuldenmanager.R;

public class DebtOverviewViewholder extends RecyclerView.ViewHolder{

    private final TextView debtorNameView, debtAmountView;
    private final View itemView;

    public DebtOverviewViewholder(View itemView) {
        super(itemView);

        debtorNameView = itemView.findViewById(R.id.debtor_name_textview);
        debtAmountView = itemView.findViewById(R.id.debtor_debt_amount);
        this.itemView = itemView;
    }

    public void setTextViews(String debtorName, int debtInCents){
        debtorNameView.setText(debtorName);
        debtAmountView.setText(convertDebtToString(debtInCents));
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

    private String convertDebtToString(int debtInCents){
        String result = "";
        if (debtInCents < 0){
            debtInCents *= -1;
            result = "-";
        }
        result += String.valueOf(debtInCents / 100) + "," + String.valueOf(debtInCents % 100);
        result += "€";
        return result;
    }

    private int chooseTextColor(int debtInCents){
        if (debtInCents < 0){
            return Color.RED;
        }
        else if (debtInCents > 0){
            return Color.GREEN;
        }
        else {
            return Color.GRAY;
        }
    }


    public interface OverviewListListener {
        void onListElementClicked(String name);
    }
}
