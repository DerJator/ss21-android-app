package com.example.schuldenmanager.bluetooth;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

import com.example.schuldenmanager.R;

public class BluetoothReceiveDialog implements View.OnClickListener{

    private final Activity activity;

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
        dialog.showAtLocation(v, Gravity.CENTER, 0, 0);
    }

    @Override
    public void onClick(View v) {
        openDialog(v);
    }
}
