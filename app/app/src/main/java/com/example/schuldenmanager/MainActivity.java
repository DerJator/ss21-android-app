package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ButtonBarLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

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
    private ViewPager2 pager;
    private static final int N_PAGES = 3;
    private static final int ADD_DEBT_SCREEN = 0;
    private static final int BALANCE_SCREEN = 1;
    private static final int OVERVIEW_SCREEN = 2;
    private static int currentPage;
    private FragmentStateAdapter pagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initUI();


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


    //Sets up intent and starts next Activity
    public void setupIntent( String name ) {
        Intent i = new Intent(this, DebtDetailActivity.class);
        i.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, name);
        startActivity(i);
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