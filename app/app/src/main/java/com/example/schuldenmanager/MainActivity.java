package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ButtonBarLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.debt_overview.DebtOverviewFragment;
import com.example.schuldenmanager.fragments.BalanceFragment;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {


    public static DataManager dataManager;
    public static final String SCREEN_KEY = "ScreenChoice";
    public static final int ADD_DEBT_SCREEN = 0;
    public static final int BALANCE_SCREEN = 1;
    public static final int OVERVIEW_SCREEN = 2;
    public static final BluetoothAdapter bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

    private ViewPager2 pager;
    private static final int N_PAGES = 3;
    private static int currentPage;
    private FragmentStateAdapter pagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initUI();
        handleIntentExtra();
        initDataManager();
    }

    @Override
    public void onBackPressed() {
        if(pager.getCurrentItem() == 0) {
            super.onBackPressed();
        } else {
            pager.setCurrentItem(pager.getCurrentItem() - 1);
        }
    }


    private void initDataManager() {
        dataManager = new DataManager(getApplicationContext());
    }

    private void initUI() {
        pager = findViewById(R.id.pager);
        pagerAdapter = new SlideAdapter(this);
        pager.setAdapter(pagerAdapter);
        pager.setCurrentItem(BALANCE_SCREEN);

        Button navToAddDebt = findViewById(R.id.add_debt_button);
        navToAddDebt.setOnClickListener(this);
        Button navToBalance = findViewById(R.id.balance_button);
        navToBalance.setOnClickListener(this);
        Button navToOverview = findViewById(R.id.overview_button);
        navToOverview.setOnClickListener(this);

    }


    //Fill in name if previous activity knows it already
    private void handleIntentExtra() {
        Intent intent = getIntent();
        if(intent.getExtras() != null){
            Bundle extras = intent.getExtras();
            if(extras.containsKey(SCREEN_KEY) ) {
                int screenId = (int) extras.get(SCREEN_KEY);
                pager.setCurrentItem( screenId, false );
            }
        }
    }


    @Override
    public void onClick(View v) {
        int destPage;
        switch( v.getId() ){
            case R.id.add_debt_button:
                destPage = ADD_DEBT_SCREEN;
                break;
            case R.id.overview_button:
                destPage = OVERVIEW_SCREEN;
                break;
            default:
                destPage = BALANCE_SCREEN;
        }
        if(destPage == pager.getCurrentItem()) {
            Toast.makeText(this, "Aktuelle Seite", Toast.LENGTH_SHORT).show();
        } else {
            pager.setCurrentItem( destPage );
        }
    }


    private class SlideAdapter extends FragmentStateAdapter {
        public SlideAdapter(FragmentActivity fa){
            super(fa);
        }

        @Override
        public Fragment createFragment(int position) {
            Fragment returnedFragment;
            switch(position){
                case ADD_DEBT_SCREEN:
                    returnedFragment = new AddDebtFragment();
                    break;
                case BALANCE_SCREEN:
                    returnedFragment = new BalanceFragment();
                    break;
                case OVERVIEW_SCREEN:
                    returnedFragment = new DebtOverviewFragment(MainActivity.this);
                    break;
                default:
                    returnedFragment = new BalanceFragment();
                    break;
            }
            return returnedFragment;
        }

        @Override
        public int getItemCount() {
            return N_PAGES;
        }
    }

    private static void setPage(int position) {
        Log.d("DEBUG", "current page: "+ position);
        currentPage = position;
    }

}