package com.example.schuldenmanager.debt_overview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import com.example.schuldenmanager.AddDebtFragment;
import com.example.schuldenmanager.DebtDetailActivity;
import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;


public class DebtOverviewFragment extends Fragment implements DebtOverviewViewholder.OverviewListListener {

    private DebtOverviewAdapter adapter;
    private View layout;
    private final Activity activity;

    public DebtOverviewFragment( Activity mainActivity ) {
        super();
        this.activity = mainActivity;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        layout = inflater.inflate(R.layout.activity_debt_overview, null);
        Log.d("DEBUG", "In onCreateView");
        initUI();
        return layout;
    }

    @Override
    public void onResume() {
        super.onResume();
        adapter.updateData();
    }

    private void initUI(){
        RecyclerView recyclerView = layout.findViewById(R.id.nameRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));

        adapter = new DebtOverviewAdapter(activity, this);
        recyclerView.setAdapter(adapter);

    }

    @Override
    public void onListElementClicked(String name) {
        Intent intent = new Intent(activity, DebtDetailActivity.class);
        intent.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, name);
        startActivity(intent);
    }

}