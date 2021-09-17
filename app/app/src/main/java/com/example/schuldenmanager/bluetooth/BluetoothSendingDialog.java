package com.example.schuldenmanager.bluetooth;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DebtEntry;

public class BluetoothSendingDialog extends BluetoothDialogs{

    DebtEntry entryToSend = null;
    BluetoothDeviceListAdapter adapter;

    public BluetoothSendingDialog(Activity activity) {
        super(activity);
    }

    public void openDialog(View v, DebtEntry entryToSend){
        super.openDialog(v);
        this.entryToSend = entryToSend;
        initDeviceListView();
    }

    private void initDeviceListView(){
        ListView listView = popupView.findViewById(R.id.bluetooth_listview);
        listView.setVisibility(View.VISIBLE);
        adapter = new BluetoothDeviceListAdapter(activity,
                R.layout.simple_list_item,
                MainActivity.bluetoothAdapter.getBondedDevices());
        listView.setAdapter(adapter);
        Log.d("SendingDialog", MainActivity.bluetoothAdapter.getBondedDevices().toString());
    }

    @Override
    protected void onBackButtonClick(PopupWindow dialog) {
        dialog.dismiss();
    }

    @Override
    protected void onSearchingButtonClick() {
        if(!MainActivity.bluetoothAdapter.isEnabled()){
            MainActivity.bluetoothAdapter.enable();
        }
        adapter.setDeviceList(MainActivity.bluetoothAdapter.getBondedDevices());
        Log.d("SendingDialog", MainActivity.bluetoothAdapter.getBondedDevices().toString());
    }
}
