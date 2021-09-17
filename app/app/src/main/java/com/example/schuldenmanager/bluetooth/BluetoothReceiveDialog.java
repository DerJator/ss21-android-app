package com.example.schuldenmanager.bluetooth;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;

import java.util.ArrayList;

public class BluetoothReceiveDialog extends BluetoothDialogs{
    private BluetoothAcceptThread bluetoothAcceptThread = null;

    public BluetoothReceiveDialog(Activity activity) {
        super(activity);
    }

    protected void onBackButtonClick(PopupWindow dialog){
        if(currentlySearching){
            popupView.findViewById(R.id.loadingPanel).setVisibility(View.INVISIBLE);
        }
        if(bluetoothAcceptThread != null){
            bluetoothAcceptThread.cancel();
        }
        dialog.dismiss();
    }

    protected void onSearchingButtonClick(){
        popupView.findViewById(R.id.loadingPanel).setVisibility(View.VISIBLE);
        if(!MainActivity.bluetoothAdapter.isEnabled()){
            MainActivity.bluetoothAdapter.enable();
        }
        Intent discoverableIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE);
        activity.startActivityForResult(discoverableIntent, REQUEST_BT_DISCOVERABLE);

        bluetoothAcceptThread = new BluetoothAcceptThread();
        bluetoothAcceptThread.start();
    }
}
