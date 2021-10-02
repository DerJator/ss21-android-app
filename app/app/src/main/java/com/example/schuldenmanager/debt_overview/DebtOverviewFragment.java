package com.example.schuldenmanager.debt_overview;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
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
import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.NameSumContainer;

import java.util.ArrayList;


public class DebtOverviewFragment extends Fragment implements DebtOverviewViewholder.OverviewListListener {

    private DebtOverviewAdapter adapter;
    private View layout;
    private Activity activity;
    private ArrayList<NameSumContainer> nameSums;
  

    //Static initializer for BalanceFragment, because creating a new non-standard constructor should be avoided
    public static DebtOverviewFragment getInstance(ArrayList<NameSumContainer> nameSums) {
        DebtOverviewFragment newFragment = new DebtOverviewFragment();
        Bundle startData = new Bundle();
        startData.putParcelableArrayList(MainActivity.NAMES_AND_SUMS_KEY, nameSums);

        return newFragment;
    }
  

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        layout = inflater.inflate(R.layout.fragment_debt_overview, null);
        initUI();
        handleInfoFromActivity();
        return layout;
    }


    @Override
    public void onResume() {
        super.onResume();
        handleInfoFromActivity();
    }


    @Override
    public void onAttach(Context context){
        super.onAttach(context);
        activity = (Activity) context;
    }


    private void initUI(){
        RecyclerView recyclerView = layout.findViewById(R.id.nameRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));

        adapter = new DebtOverviewAdapter(getActivity(), this);
        recyclerView.setAdapter(adapter);
        recyclerView.addItemDecoration(new DividerItemDecoration(recyclerView.getContext(), DividerItemDecoration.VERTICAL));
    }


    private void handleInfoFromActivity(){
        Bundle data = getArguments();
        if( data != null ){
            nameSums = data.getParcelableArrayList(MainActivity.NAMES_AND_SUMS_KEY);
            adapter.updateData(nameSums);
        }
    }


    @Override
    public void onListElementClicked(String name) {
        Intent intent = new Intent(activity, DebtDetailActivity.class);
        intent.putExtra(DebtDetailActivity.ADD_DEBT_NAME_KEY, name);
        startActivity(intent);
    }

}