package com.example.schuldenmanager.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.schuldenmanager.R;

import java.util.ArrayList;
import java.util.Set;

public class BluetoothDeviceListAdapter extends ArrayAdapter {

    private ArrayList<BluetoothDevice> deviceList;
    private DeviceListener deviceListener;

    public BluetoothDeviceListAdapter(@NonNull Context context, int resource, DeviceListener listener) {
        super(context, resource, new ArrayList<>());
        this.deviceList = new ArrayList<>();
        deviceListener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Context context = getContext();
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View customItem =inflater.inflate(R.layout.simple_list_item, parent, false);

        BluetoothDevice bluetoothDevice = deviceList.get(position);
        TextView textView = customItem.findViewById(R.id.simple_text_list_element);
        String name = bluetoothDevice.getName();
        if(name == null){
            name = bluetoothDevice.getAddress();
        }
        textView.setText(name);

        customItem.setOnClickListener(v -> deviceListener.onDeviceSelected(bluetoothDevice));

        return customItem;
    }

    @Override
    public int getCount() {
        return deviceList.size();
    }

    public void setDeviceList(Set<BluetoothDevice> deviceList){
        this.deviceList = new ArrayList<>(deviceList);
        notifyDataSetChanged();
    }

    public void addDevice(BluetoothDevice device){
        for(BluetoothDevice listedDevice: deviceList){
            // a device must not appear twice in the list
            if(listedDevice.getAddress().equals(device.getAddress())) return;
        }
        this.deviceList.add(device);
        notifyDataSetChanged();
    }

    public interface DeviceListener{
        void onDeviceSelected(BluetoothDevice bluetoothDevice);
    }
}
