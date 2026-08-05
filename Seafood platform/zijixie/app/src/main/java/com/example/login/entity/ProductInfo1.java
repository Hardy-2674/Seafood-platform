package com.example.login.entity;
import java.io.Serializable;
public class ProductInfo1 implements Serializable{

    private int product_id;
    private int product_img;
    private String product_title;
    private String product_details;
    private int product_price1;



    private String product_ph;
    public ProductInfo1(int product_id, int product_img, String product_title, String product_details, int product_price1, String product_ph) {
        this.product_id = product_id;
        this.product_img = product_img;
        this.product_title = product_title;
        this.product_details = product_details;
        this.product_price1 = product_price1;
        this.product_ph = product_ph;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public int getProduct_img() {
        return product_img;
    }

    public void setProduct_img(int product_img) {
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

}
