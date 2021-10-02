package com.example.schuldenmanager;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.schuldenmanager.bluetooth.BluetoothSendingDialogActivity;
import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.database.DebtEntry;

import java.lang.reflect.Array;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class DebtDetailListAdapter extends ArrayAdapter {

    private final Activity activity;

    public interface DebtEntryDeleteButtonListener{
        void onSingleItemDeleteButtonClicked(int position);
    }

    private DebtEntryDeleteButtonListener debtEntryDeleteButtonListener = null;
    private ArrayList<DebtEntry> data;
    public DebtDetailListAdapter(Activity activity, int xmlID, ArrayList<DebtEntry> data){
        super(activity, xmlID, data);
        this.data = data;
        this.activity = activity;
    }

    public void setListener(DebtEntryDeleteButtonListener listener){
        this.debtEntryDeleteButtonListener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Context context = getContext();

        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View customItem =inflater.inflate(R.layout.list_item_debt_detail_activity, parent, false);

        DebtEntry entry = data.get(position);
        TextView amountTV = customItem.findViewById(R.id.debt_detail_list_item_amount);
        TextView reasonTV = customItem.findViewById(R.id.debt_detail_list_item_reason);
        TextView dateTV = customItem.findViewById(R.id.debt_detail_list_item_date);
        ImageButton deleteBtn = customItem.findViewById(R.id.debt_detail_list_item_delete_btn);
        ImageButton bluetoothBtn = customItem.findViewById(R.id.bluetooth_send_button);
        bluetoothBtn.setEnabled(MainActivity.bluetoothAdapter != null); // if bluetooth not available, disable button

        boolean allEuroValues = Money.checkIfAllEuro( data );
        amountTV.setText( Money.getMoneyString(entry.amount, true, allEuroValues) );

        if(entry.amount < 0){
            amountTV.setTextColor(context.getColor(R.color.red));
        }else{
            amountTV.setTextColor(context.getColor(R.color.green));
        }
        reasonTV.setText(entry.reason);
        DateFormat dateFormatter = new SimpleDateFormat( context.getString(R.string.date_format) );
        SpannableStringBuilder dateString = new SpannableStringBuilder( "\uD83D\uDCC6 " );
        dateString.append(dateFormatter.format(entry.date));

        if(entry.deadline.compareTo(DataManager.NULL_DATE) != 0) {
            int colorStart = dateString.length();
            dateString.append("\n\uD83D\uDD51 ");
            dateString.append(dateFormatter.format(entry.deadline));
            dateString.setSpan(new ForegroundColorSpan(getContext().getColor(R.color.red)), colorStart, dateString.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        dateTV.setText(dateString);

        deleteBtn.setOnClickListener(v -> {
            debtEntryDeleteButtonListener.onSingleItemDeleteButtonClicked(position);
        });
        bluetoothBtn.setOnClickListener(v -> {
            Intent bluetoothDialogIntent = new Intent(activity, BluetoothSendingDialogActivity.class);
            ArrayList<DebtEntry> debtEntries = new ArrayList<>();
            debtEntries.add(entry);
            bluetoothDialogIntent.putExtra(BluetoothSendingDialogActivity.SEND_DEBT_CODE, debtEntries);
            activity.startActivity(bluetoothDialogIntent);
        });
        return customItem;
    }
}