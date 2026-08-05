package com.example.login.entity;

import java.io.Serializable;

public class ProductInfo implements Serializable {
    private int product_id;
    private byte[] product_img;
    private String product_title;
    private String product_details;
    private int product_price;


    private String product_ph;

    public ProductInfo(int product_id, byte[] product_img, String product_title, String product_details, int product_price,String product_ph) {
        this.product_id = product_id;
        this.product_img = product_img;
        this.product_title = product_title;
        this.product_details = product_details;
        this.product_price = product_price;
        this.product_ph=product_ph;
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

    public String getProduct_ph() {
        return product_ph;
    }

    public void setProduct_ph(String product_ph) {
        this.product_ph = product_ph;
    }

    public void setProduct_details(String product_details) {
        this.product_details = product_details;
    }

    public int getProduct_price() {
        return product_price;
    }

    public void setProduct_price(int product_price) {
        this.product_price = product_price;
    }
}
