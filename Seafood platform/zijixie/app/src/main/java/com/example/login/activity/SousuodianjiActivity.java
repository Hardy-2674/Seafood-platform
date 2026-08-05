package com.example.login.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.login.R;
import com.example.login.entity.OrderInfo;

public class SousuodianjiActivity extends AppCompatActivity {
    private ImageView product_img;
    private TextView product_title;
    private TextView product_price;
    private TextView product_details;
    private TextView product_ph;
    private TextView jiaoyanma;
    private OrderInfo orderInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sousuodianji);
        orderInfo = (OrderInfo) getIntent().getSerializableExtra("orderInfo");

        findViewById(R.id.toolbar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                finish();
            }
        });
        product_img = findViewById(R.id.product_img);
        product_title = findViewById(R.id.product_title);
        product_price = findViewById(R.id.product_price);
        product_details = findViewById(R.id.product_details);
        product_ph = findViewById(R.id.product_ph);
        jiaoyanma = findViewById(R.id.jiaoyanma);
        orderInfo = (OrderInfo) getIntent().getSerializableExtra("orderInfo");
        if (null != orderInfo) {
            byte[] productImg = orderInfo.getProduct_img();
            if (productImg != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(productImg, 0, productImg.length);
                product_img.setImageBitmap(bitmap);
            }
            product_title.setText(orderInfo.getProduct_title());
            product_details.setText(orderInfo.getProduct_details());
            product_ph.setText(orderInfo.getProduct_ph());
            jiaoyanma.setText(orderInfo.getJiaoyanma()+"");
            product_price.setText(orderInfo.getProduct_price() +"");


        }
    }
}