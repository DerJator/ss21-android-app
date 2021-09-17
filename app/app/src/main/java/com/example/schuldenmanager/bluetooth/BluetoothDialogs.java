package com.example.schuldenmanager.bluetooth;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.graphics.Point;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;

public abstract class BluetoothDialogs implements View.OnClickListener {

    protected final Activity activity;
    protected View popupView = null;
    protected boolean currentlySearching = false;

    public final static int REQUEST_ENABLE_BT = 816370075;
    public final static int REQUEST_BT_DISCOVERABLE = 1;

    public BluetoothDialogs(Activity activity){
        this.activity = activity;
    }

    public void openDialog(View v){
        LayoutInflater inflater = activity.getLayoutInflater();
        popupView = inflater.inflate(R.layout.bluetooth_receive_dialog, null);

        Display display = activity.getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        PopupWindow dialog = new PopupWindow(popupView,
                size.x - 50,
                size.y - 200,
                false);

        TextView deviceNameView = popupView.findViewById(R.id.name_of_device_inserter);
        deviceNameView.setText(MainActivity.bluetoothAdapter.getName());

        initButtons(dialog);
        dialog.showAtLocation(v, Gravity.CENTER, 0, 0);
    }

    private void initButtons(PopupWindow dialog){
        Button backButton = popupView.findViewById(R.id.go_back_button);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackButtonClick(dialog);
            }
        });
        Button searchingButton = popupView.findViewById(R.id.bluetooth_searching_button);
        searchingButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchingButton.setEnabled(false);
                onSearchingButtonClick();
            }
        });
    }

    protected abstract void onBackButtonClick(PopupWindow dialog);

    protected abstract void onSearchingButtonClick();

    @Override
    public void onClick(View v) {
        openDialog(v);
    }
}
