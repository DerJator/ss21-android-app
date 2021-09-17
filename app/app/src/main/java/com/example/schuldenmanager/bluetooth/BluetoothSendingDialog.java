package com.example.schuldenmanager.bluetooth;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.LauncherApps;
import android.util.Log;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DebtEntry;

import java.util.ArrayList;
import java.util.Set;

public class BluetoothSendingDialog extends BluetoothDialogs{

    DebtEntry entryToSend = null;
    BluetoothDeviceListAdapter adapter;

    // Create a BroadcastReceiver for ACTION_FOUND.
    private final BroadcastReceiver receiver = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (BluetoothDevice.ACTION_FOUND.equals(action)) {
                // Discovery has found a device. Get the BluetoothDevice
                // object and its info from the Intent.
                BluetoothDevice device = intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE);
                String deviceName = device.getName();
                String deviceHardwareAddress = device.getAddress(); // MAC address
                Log.d("DialogReceiver", "Found " + deviceName);
                if (adapter != null){
                    adapter.addDevice(device);
                }
            }
        }
    };


    public BluetoothSendingDialog(Activity activity) {
        super(activity);
    }

    public void openDialog(View v, DebtEntry entryToSend){
        super.openDialog(v);
        this.entryToSend = entryToSend;
        initDeviceListView();
        initBroadcastReceiver();
    }

    private void initDeviceListView(){
        ListView listView = popupView.findViewById(R.id.bluetooth_listview);
        listView.setVisibility(View.VISIBLE);
        adapter = new BluetoothDeviceListAdapter(activity,
                R.layout.simple_list_item);
        listView.setAdapter(adapter);
        Log.d("SendingDialog", MainActivity.bluetoothAdapter.getBondedDevices().toString());
    }

    private void initBroadcastReceiver(){
        IntentFilter filter = new IntentFilter(BluetoothDevice.ACTION_FOUND);
        activity.registerReceiver(receiver, filter);
    }

    @Override
    protected void onBackButtonClick(PopupWindow dialog) {
        dialog.dismiss();
        MainActivity.bluetoothAdapter.cancelDiscovery();
        activity.unregisterReceiver(receiver);
    }

    @Override
    protected void onSearchingButtonClick() {
        if(!MainActivity.bluetoothAdapter.isEnabled()){
            MainActivity.bluetoothAdapter.enable();
        }
        if(!MainActivity.bluetoothAdapter.startDiscovery()){
            Log.e("SendingDialog", "Discovery could not be started!");
        }
        Log.d("SendingDialog", MainActivity.bluetoothAdapter.getBondedDevices().toString());
    }
}
