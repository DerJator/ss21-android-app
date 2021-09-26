package com.example.schuldenmanager.debt_overview;

import androidx.annotation.NonNull;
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

import com.example.schuldenmanager.DebtDetailActivity;
import com.example.schuldenmanager.R;


public class DebtOverviewFragment extends Fragment implements DebtOverviewViewholder.OverviewListListener {

    private DebtOverviewAdapter adapter;
    private View layout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        layout = inflater.inflate(R.layout.fragment_debt_overview, null);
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
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));

        adapter = new DebtOverviewAdapter(getActivity(), this);
        recyclerView.setAdapter(adapter);

    }

    @Override
    public void onListElementClicked(String name) {
        Intent intent = new Intent(getActivity(), DebtDetailActivity.class);
        intent.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, name);
        startActivity(intent);
    }

}