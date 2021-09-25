package com.example.schuldenmanager.debt_overview;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.schuldenmanager.DebtDetailActivity;
import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.NameSumContainer;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.jar.Attributes;


public class DebtOverviewFragment extends Fragment implements DebtOverviewViewholder.OverviewListListener {

    private DebtOverviewAdapter adapter;
    private View layout;
    private final Activity activity;
    private ArrayList<NameSumContainer> nameSums;

    public DebtOverviewFragment(Activity mainActivity, ArrayList<NameSumContainer> nameSums) {
        super();
        this.activity = mainActivity;
        this.nameSums = nameSums;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        layout = inflater.inflate(R.layout.fragment_debt_overview, null);
        initUI();
        adapter.updateData(nameSums);
        return layout;
    }


    @Override
    public void onResume() {
        super.onResume();
        handleInfoFromActivity();
    }


    private void initUI(){
        RecyclerView recyclerView = layout.findViewById(R.id.nameRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));

        adapter = new DebtOverviewAdapter(activity, this);
        recyclerView.setAdapter(adapter);

    }


    private void handleInfoFromActivity(){
        Bundle data = getArguments();
        if( data != null ){
            nameSums = data.getParcelableArrayList(MainActivity.FRAGMENT_OVERVIEW_KEY);
            adapter.updateData(nameSums);
        }
    }


    @Override
    public void onListElementClicked(String name) {
        Intent intent = new Intent(activity, DebtDetailActivity.class);
        intent.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, name);
        startActivity(intent);
    }

}