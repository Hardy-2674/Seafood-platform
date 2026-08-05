package com.example.login.entity;

import java.io.Serializable;

public class CeshiInfo implements Serializable {
    private int ceshi_id;
    private int product_leixing;
    private int product_id;
    private byte[] product_img; // 存储图片字节数组
    private String product_title;
    private String product_details;
    private int product_price1;
    private String product_ph;

    public CeshiInfo(int ceshi_id, int product_leixing, int product_id, byte[] product_img, String product_title, String product_details, int product_price1, String product_ph) {
        this.ceshi_id = ceshi_id;
        this.product_leixing = product_leixing;
        this.product_id = product_id;
        this.product_img = product_img;
        this.product_title = product_title;
        this.product_details = product_details;
        this.product_price1 = product_price1;
        this.product_ph = product_ph;
    }

    public int getCeshi_id() {
        return ceshi_id;
    }

    public void setCeshi_id(int ceshi_id) {
        this.ceshi_id = ceshi_id;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public byte[] getProduct_img() {
        return product_img;
    }

    public void setProduct_img(byte[] product_img) {
        this.product_img = product_img;
    }

    public String getProduct_title() {
        return product_title;
    }

    public void setProduct_title(String product_title) {
        this.product_title = product_title;
    }

    public String getProduct_details() {
        return product_details;
    }

    public void setProduct_details(String product_details) {
        this.product_details = product_details;
    }

    public int getProduct_price1() {
        return product_price1;
    }

    public void setProduct_price1(int product_price1) {
        this.product_price1 = product_price1;
    }

    public String getProduct_ph() {
        return product_ph;
    }

    public void setProduct_ph(String product_ph) {
        this.product_ph = product_ph;
    }

    public int getProduct_leixing() {
        return product_leixing;
    }

    public void setProduct_leixing(int product_leixing) {
        this.product_leixing = product_leixing;
    }
}
