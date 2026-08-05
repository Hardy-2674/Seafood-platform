package com.example.login.utils;

import com.example.login.entity.CeshiInfo;

public class DataHolder {
    private static DataHolder instance;
    private CeshiInfo ceshiInfo;

    private DataHolder() {}

    public static synchronized DataHolder getInstance() {
        if (instance == null) {
            instance = new DataHolder();
        }
        return instance;
    }

    public void setCeshiInfo(CeshiInfo ceshiInfo) {
        this.ceshiInfo = ceshiInfo;
    }

    public CeshiInfo getCeshiInfo() {
        return ceshiInfo;
    }
}