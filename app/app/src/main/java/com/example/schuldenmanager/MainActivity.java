package com.example.schuldenmanager;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import android.bluetooth.BluetoothAdapter;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.database.DebtEntry;
import com.example.schuldenmanager.database.NameSumContainer;
import com.example.schuldenmanager.debt_overview.DebtOverviewFragment;
import com.example.schuldenmanager.fragments.AddDebtFragment;
import com.example.schuldenmanager.fragments.BalanceFragment;
import com.example.schuldenmanager.notifications.NotificationReceiver;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {


    public static DataManager dataManager;
    public static final String SCREEN_KEY = "ScreenChoice";
    public static final String NEXT_DEBT_KEY = "NextDebtKey";
    public static final String NAMES_AND_SUMS_KEY = "NamesAndSumsKey";
    public static final String BALANCE_KEY = "BalanceKey";
    public static final int ADD_DEBT_SCREEN = 0;
    public static final int BALANCE_SCREEN = 1;
    public static final int OVERVIEW_SCREEN = 2;
    public static final BluetoothAdapter bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

    public ArrayList<DebtEntry> debtData;
    public ArrayList<NameSumContainer> namesAndSums;
    public int balance;


    private ViewPager2 pager;
    private static final int N_PAGES = 3;
    private ImageButton navToAddDebt, navToBalance, navToOverview;
    private Fragment addDebtFragment, balanceFragment, overviewFragment;
    private DebtEntry nextDebt;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initDataManager();
        refreshData();
        addDebtFragment = new AddDebtFragment();
        balanceFragment = BalanceFragment.newInstance(balance);
        overviewFragment = DebtOverviewFragment.getInstance(namesAndSums);
        overviewFragment.onAttach(this);
        initUI();
        updateAddNewDebtInfo();
        handleIntentExtra();
        myAlarm();
    }


    @Override
    protected void onResume() {
        super.onResume();
        refreshData();
        updateAddNewDebtInfo();
        sendInfoToOverview();
        findNearestDeadline();
        sendInfoToBalanceFragment();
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
        //set up Views
        navToAddDebt = findViewById(R.id.add_debt_button);
        navToAddDebt.setOnClickListener(this);
        navToBalance = findViewById(R.id.balance_button);
        navToBalance.setOnClickListener(this);
        navToOverview = findViewById(R.id.overview_button);
        navToOverview.setOnClickListener(this);

        //set up pager
        pager = findViewById(R.id.pager);
        FragmentStateAdapter pagerAdapter = new SlideAdapter(this);
        pager.setAdapter(pagerAdapter);
        ViewPager2.OnPageChangeCallback callbackObject = new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                setActiveButton(position);
                updateAddNewDebtInfo();
            }
        };
        pager.registerOnPageChangeCallback(callbackObject);

        //Select starting screen
        pager.setCurrentItem(BALANCE_SCREEN, false);
    }


    //If there are no entries, make info where to add a new debt visible on Balance and OverviewActivity
    private void updateAddNewDebtInfo() {
        if(namesAndSums != null && namesAndSums.isEmpty() &&
                pager.getCurrentItem() != ADD_DEBT_SCREEN) {
            findViewById(R.id.linearLayoutArrow).setVisibility(View.VISIBLE);
            findViewById(R.id.add_new_entries_text).setVisibility(View.VISIBLE);
        } else {
            findViewById(R.id.linearLayoutArrow).setVisibility(View.INVISIBLE);
            findViewById(R.id.add_new_entries_text).setVisibility(View.INVISIBLE);
        }
    }


    //Fill in name if previous activity knows it already
    private void handleIntentExtra() {
        Intent intent = getIntent();
        if(intent.getExtras() != null){
            Bundle extras = intent.getExtras();
            if( extras.containsKey(SCREEN_KEY) ) {
                int screenId = (int) extras.get(SCREEN_KEY);
                pager.setCurrentItem( screenId, false );
            }
        }
    }




    //Send information to the BalanceFragment
    private void sendInfoToBalanceFragment() {
        Bundle bundle = new Bundle();
        if( nextDebt != null && nextDebt.deadline.compareTo( DataManager.NULL_DATE ) != 0 ) {
            bundle.putSerializable(NEXT_DEBT_KEY, nextDebt);
        }
        bundle.putSerializable(BALANCE_KEY, balance);
        balanceFragment.setArguments(bundle);
    }


    //Send names and debts to the OverviewFragment
    public void sendInfoToOverview() {
        Bundle overviewBundle = new Bundle();
        overviewBundle.putParcelableArrayList(NAMES_AND_SUMS_KEY, namesAndSums);
        overviewFragment.setArguments( overviewBundle );
    }


    @Override
    public void onClick(View v) { changePage(v,true); }


    //Handle ButtonClick of navigation buttons
    private void changePage( View v, boolean withAnimation ) {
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
            Toast toast = Toast.makeText(this, R.string.current_page, Toast.LENGTH_SHORT);
            toast.setGravity(Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL, 0, 0);
            toast.show();
        } else {
            pager.setCurrentItem( destPage );
        }
    }


    private void setActiveButton(int currentPage) {
        for( ImageButton button : new ImageButton[]{navToAddDebt, navToBalance, navToOverview} ){
            button.setColorFilter( getColor(R.color.light_blue) );
        }
        ImageButton activeButton;
        switch(currentPage) {
            case ADD_DEBT_SCREEN:
                activeButton = navToAddDebt;
                break;
            case OVERVIEW_SCREEN:
                activeButton = navToOverview;
                break;
            default:
                activeButton = navToBalance;
                break;
        }
        activeButton.setColorFilter( getColor(R.color.white) );
    }


    private class SlideAdapter extends FragmentStateAdapter {
        public SlideAdapter(FragmentActivity fa){
            super(fa);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            Fragment returnedFragment;
            switch(position){
                case ADD_DEBT_SCREEN:
                    returnedFragment = addDebtFragment;
                    break;
                case OVERVIEW_SCREEN:
                    returnedFragment = overviewFragment;
                    break;
                default:
                    returnedFragment = balanceFragment;
                    break;
            }
            return returnedFragment;
        }

        @Override
        public int getItemCount() {
            return N_PAGES;
        }
    }


    // alarm manager to check for com.example.schuldenmanager.notifications daily
    public void myAlarm() {

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 7);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 30);

        if (calendar.getTime().compareTo(new Date()) < 0)
            calendar.add(Calendar.DAY_OF_MONTH, 1);

        Intent intent = new Intent(getApplicationContext(), NotificationReceiver.class);
        intent.setAction("foo2");
        PendingIntent pendingIntent = PendingIntent.getBroadcast(getApplicationContext(), 100, intent, PendingIntent.FLAG_UPDATE_CURRENT);
        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);

        if (alarmManager != null) {
            alarmManager.setRepeating(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), AlarmManager.INTERVAL_DAY, pendingIntent);
        }
    }


    public Date findNearestDeadline() {
        Date minDate = DataManager.NULL_DATE;
        for(DebtEntry entry : debtData) {
            if(minDate.compareTo( DataManager.NULL_DATE ) == 0){
                nextDebt = entry;
                minDate = entry.deadline;
            } else {
                if (entry.deadline.compareTo( DataManager.NULL_DATE ) != 0 && entry.deadline.compareTo(minDate) < 0){
                    nextDebt = entry;
                    minDate = entry.deadline;
                }
            }
        }
        return minDate;
    }

    public void refreshData() {
        balance = 0;
        debtData = dataManager.getData();
        namesAndSums = dataManager.getNamesAndSumsOfDebts();
        for(DebtEntry entry : debtData) {
            balance += entry.amount;
        }
    }
}