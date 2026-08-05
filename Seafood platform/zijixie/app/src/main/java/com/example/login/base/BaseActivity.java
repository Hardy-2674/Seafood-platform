package com.example.login.base;

import android.os.Bundle;
import android.os.PersistableBundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public abstract class BaseActivity extends AppCompatActivity {
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResId());
        initViews();
        setListener();
        initData();
    }

    /**
     * 加载布局文件
     * @return
     */
    protected abstract int getLayoutResId();

    /**
     * 初始化控件
     */


    protected abstract void initViews();
    /**
     * 点击事件
     */
    protected abstract void setListener();
    /**
     * 初始化数据
     */
    protected abstract void initData();
}
