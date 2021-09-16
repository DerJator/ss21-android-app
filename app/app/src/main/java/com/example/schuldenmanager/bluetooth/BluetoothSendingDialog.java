package com.example.schuldenmanager.bluetooth;

import android.app.Activity;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;

public class BluetoothSendingDialog extends BluetoothDialogs{

    public BluetoothSendingDialog(Activity activity) {
        super(activity);
    }

    @Override
    public void openDialog(View v) {
        super.openDialog(v);
        initDeviceListView();
    }

    private void initDeviceListView(){
        ListView listView = popupView.findViewById(R.id.bluetooth_listview);
        listView.setVisibility(View.VISIBLE);
        BluetoothDeviceListAdapter adapter = new BluetoothDeviceListAdapter(activity,
                R.layout.simple_list_item,
                MainActivity.bluetoothAdapter.getBondedDevices());
        listView.setAdapter(adapter);
    }

    @Override
    protected void onBackButtonClick(PopupWindow dialog) {
        dialog.dismiss();
    }

    @Override
    protected void onSearchingButtonClick() {

    }
}
