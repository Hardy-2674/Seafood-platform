package com.example.login.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.MenuItem;

import com.example.login.R;
import com.example.login.fragment.CarFragment;
import com.example.login.fragment.ShangjiaHomeFragment;
import com.example.login.fragment.HomeFragment;
import com.example.login.fragment.MineFragment;
import com.example.login.fragment.OrderFragment;
import com.example.login.fragment.SousuoFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    private HomeFragment mHomeFragment;
    private CarFragment mCarFragment;
    private OrderFragment mOrderFragment;
    private MineFragment mMineFragment;
    private BottomNavigationView mBottomNavigationView;
    private SousuoFragment mSousuoFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        //初始化控件
        mBottomNavigationView = findViewById(R.id.bottomNavigationView);

        //设置点击事件
        mBottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                if (item.getItemId() == R.id.home) {
                    selectedFragment(0);

                } else if (item.getItemId() == R.id.car) {
                    selectedFragment(1);
                } else if (item.getItemId() == R.id.order) {
                    selectedFragment(2);
                } else if (item.getItemId() == R.id.mine){
                    selectedFragment(3);
                } else if (item.getItemId() == R.id.sousuo) {
                    selectedFragment(4);
                } else{
                    selectedFragment(5);
                }
                return true;
            }
        });


        //默认首页选中
        selectedFragment(0);
    }


    private void selectedFragment(int position) {
        FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
        hideFragment(fragmentTransaction);
        if (position == 0) {
            if (mHomeFragment == null) {
                mHomeFragment = new HomeFragment();
                fragmentTransaction.add(R.id.content, mHomeFragment);
            } else {
                fragmentTransaction.show(mHomeFragment);
            }
        } else if (position == 1) {
            if (mCarFragment == null) {
                mCarFragment = new CarFragment();
                fragmentTransaction.add(R.id.content, mCarFragment);
            } else {
                fragmentTransaction.show(mCarFragment);
                mCarFragment.loadData();

            }

        } else if (position == 2) {
            if (mOrderFragment == null) {
                mOrderFragment = new OrderFragment();
                fragmentTransaction.add(R.id.content, mOrderFragment);
            } else {
                fragmentTransaction.show(mOrderFragment);
                mOrderFragment.loadData();
            }
        }else if (position ==3){
            if(mMineFragment==null)
            {
                mMineFragment=new MineFragment();
                fragmentTransaction.add(R.id.content,mMineFragment);

            }
            else{
                fragmentTransaction.show(mMineFragment);
            }
        }else {
            if(mSousuoFragment ==null)
            {
                mSousuoFragment =new SousuoFragment();
                fragmentTransaction.add(R.id.content, mSousuoFragment);

            }
            else{
                fragmentTransaction.show(mSousuoFragment);
            }
        }
        //一定要提交
        fragmentTransaction.commit();

        }

        private void hideFragment (FragmentTransaction fragmentTransaction){
            if (mHomeFragment != null) {
                fragmentTransaction.hide(mHomeFragment);

            }
            if (mCarFragment != null) {
                fragmentTransaction.hide(mCarFragment);
            }
            if (mOrderFragment != null) {
                fragmentTransaction.hide(mOrderFragment);
            }
            if (mMineFragment != null) {
                fragmentTransaction.hide(mMineFragment);
            }
            if (mSousuoFragment != null) {
                fragmentTransaction.hide(mSousuoFragment);
            }
        }
    }