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

public class BluetoothReceiveDialog implements View.OnClickListener{

    private final Activity activity;

    public final static int REQUEST_ENABLE_BT = 816370075;

    public BluetoothReceiveDialog(Activity activity){
        this.activity = activity;
    }

    public void openDialog(View v){
        LayoutInflater inflater = activity.getLayoutInflater();
        View popupView = inflater.inflate(R.layout.bluetooth_receive_dialog, null);

        Display display = activity.getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        PopupWindow dialog = new PopupWindow(popupView,
                size.x - 50,
                size.y - 200,
                true);

        TextView deviceNameView = popupView.findViewById(R.id.name_of_device_inserter);
        deviceNameView.setText(MainActivity.bluetoothAdapter.getName());

        initButtons(popupView, dialog);
        initDeviceListView(popupView);
        dialog.showAtLocation(v, Gravity.CENTER, 0, 0);
    }

    private void initDeviceListView(View popupView){
        ListView listView = popupView.findViewById(R.id.bluetooth_listview);
        BluetoothDeviceListAdapter adapter = new BluetoothDeviceListAdapter(activity,
                R.layout.simple_list_item,
                MainActivity.bluetoothAdapter.getBondedDevices());
        listView.setAdapter(adapter);
   }

    private void initButtons(View popupView, PopupWindow dialog){
        Button backButton = popupView.findViewById(R.id.go_back_button);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }

    @Override
    public void onClick(View v) {
        if(!MainActivity.bluetoothAdapter.isEnabled()){
            MainActivity.bluetoothAdapter.enable();
        }
        openDialog(v);
    }
}
