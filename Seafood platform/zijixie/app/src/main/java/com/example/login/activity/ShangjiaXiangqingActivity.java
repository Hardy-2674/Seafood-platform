package com.example.login.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.login.R;
import com.example.login.base.BaseActivity;
import com.example.login.db.CeshiDbHelper;
import com.example.login.entity.CeshiInfo;

public class ShangjiaXiangqingActivity extends BaseActivity {

    private ImageView product_img;
    private TextView product_title;
    private TextView product_price;
    private TextView product_details;
    private CeshiInfo ceshiInfo;
    private Button btnOffShelf;

    @Override
    protected int getLayoutResId() {
        return R.layout.activity_shangjia_xiangqing;
    }

    @Override
    protected void initViews() {
        findViewById(R.id.toolbar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                finish();
            }
        });
        product_img = findViewById(R.id.product_img);
        product_price = findViewById(R.id.product_price);
        product_title = findViewById(R.id.product_title);
        product_details = findViewById(R.id.product_details);
        btnOffShelf = findViewById(R.id.btn_off_shelf);

        btnOffShelf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ceshiInfo != null) {
                    CeshiDbHelper dbHelper = CeshiDbHelper.getInstance(ShangjiaXiangqingActivity.this);
                    dbHelper.deleteProduct(ceshiInfo);
                    Toast.makeText(ShangjiaXiangqingActivity.this, "商品已下架", Toast.LENGTH_SHORT).show();
                    setResult(1000);
                    finish(); // 下架后关闭当前页面
                }
            }
        });
    }

    @Override
    protected void setListener() {


    }

    @Override
    protected void initData() {
        ceshiInfo = (CeshiInfo) getIntent().getSerializableExtra("ceshiInfo");
        if (null != ceshiInfo) {
            product_title.setText(ceshiInfo.getProduct_title());
            byte[] productImg = ceshiInfo.getProduct_img();
            if (productImg != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(productImg, 0, productImg.length);
               product_img.setImageBitmap(bitmap);
            }
            product_details.setText(ceshiInfo.getProduct_details());
           product_price.setText(ceshiInfo.getProduct_price1() + "");
        }
    }
}