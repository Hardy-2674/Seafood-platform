package com.example.login.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.MenuItem;

import com.example.login.R;
import com.example.login.fragment.ShangjiaHomeFragment;
import com.example.login.fragment.ShangjiaMineFragment;
import com.example.login.fragment.ShangjiaOrderFragment;
import com.example.login.fragment.ShangjiaTianjiaFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainShangjiaActivity extends AppCompatActivity {
    private ShangjiaHomeFragment mShangjiaHomeFragment;
    private ShangjiaMineFragment mShangjiaMineFragment;
    private ShangjiaOrderFragment mShangjiaOrderFragment;
    private ShangjiaTianjiaFragment mShangjiaTianjiaFragment;

    private BottomNavigationView mshangjiaBottomNavigationView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_shangjia);
        //初始化控件
        mshangjiaBottomNavigationView = findViewById(R.id.shangjiabottomNavigationView);
        //设置点击事件
        mshangjiaBottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                if (item.getItemId() == R.id.shangjiahome) {
                    shangjiaselectedFragment(0);

//                } else if (item.getItemId() == R.id.tianjia) {
//                    shangjiaselectedFragment(1);
//                } else if (item.getItemId() == R.id.shangjiaorder) {
//                    shangjiaselectedFragment(2);
                } else if (item.getItemId() == R.id.shangjiamine){
                    shangjiaselectedFragment(3);
                }
                return true;
            }
        });
        //默认首页选中
        shangjiaselectedFragment(0);
    }

    private void shangjiaselectedFragment(int position) {
        FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
        shangjiahideFragment(fragmentTransaction);
        if (position == 0) {
            if (mShangjiaHomeFragment == null) {
                mShangjiaHomeFragment = new ShangjiaHomeFragment();
                fragmentTransaction.add(R.id.content, mShangjiaHomeFragment);
            } else {
                fragmentTransaction.show(mShangjiaHomeFragment);
            }
        } else if (position == 1) {
            if (mShangjiaTianjiaFragment == null) {
                mShangjiaTianjiaFragment = new ShangjiaTianjiaFragment();
                fragmentTransaction.add(R.id.content, mShangjiaTianjiaFragment);
            } else {
                //fragmentTransaction.show(mShangjiaTianjiaFragment);
                //mShangjiaTianjiaFragment.loadData();

            }

        } else if (position == 2) {
            if (mShangjiaOrderFragment == null) {
                mShangjiaOrderFragment = new ShangjiaOrderFragment();
                fragmentTransaction.add(R.id.content, mShangjiaOrderFragment);
            } else {
                fragmentTransaction.show(mShangjiaOrderFragment);
                //mShangjiaOrderFragment.loadData();
            }
        }else if (position ==3){
            if(mShangjiaMineFragment==null)
            {
                mShangjiaMineFragment=new ShangjiaMineFragment();
                fragmentTransaction.add(R.id.content,mShangjiaMineFragment);

            }
            else{
                fragmentTransaction.show(mShangjiaMineFragment);
            }
        }
        //一定要提交
        fragmentTransaction.commit();

    }

    private void shangjiahideFragment (FragmentTransaction fragmentTransaction){
        if (mShangjiaTianjiaFragment != null) {
            //fragmentTransaction.hide(mShangjiaTianjiaFragment);
        }
        if (mShangjiaOrderFragment != null) {
            fragmentTransaction.hide(mShangjiaOrderFragment);
        }
        if (mShangjiaMineFragment != null) {
            fragmentTransaction.hide(mShangjiaMineFragment);
        }
        if (mShangjiaHomeFragment != null) {
            fragmentTransaction.hide(mShangjiaHomeFragment);
        }
    }

}