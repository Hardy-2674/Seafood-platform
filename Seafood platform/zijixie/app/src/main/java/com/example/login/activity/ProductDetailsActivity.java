package com.example.login.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.login.R;
import com.example.login.db.CarDbHelper;
import com.example.login.entity.CeshiInfo;
import com.example.login.entity.ProductInfo;
import com.example.login.entity.UserInfo;

public class ProductDetailsActivity extends AppCompatActivity {
    private ImageView product_img;
    private TextView product_title;
    private TextView product_price;
    private TextView product_details;
    private CeshiInfo ceshiInfo;
    private TextView product_ph;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);
        //获取传递数据
        ceshiInfo =(CeshiInfo) getIntent().getSerializableExtra("ceshiInfo");

        //返回
        findViewById(R.id.toolbar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                finish();
            }
        });

        //初始化控件
        product_img =findViewById(R.id.product_img);
        product_title =findViewById(R.id.product_title);
        product_price =findViewById(R.id.product_price);
        product_details =findViewById(R.id.product_details);
        //product_ph =findViewById(R.id.product_ph);

        //设置数据
        ceshiInfo =(CeshiInfo)getIntent().getSerializableExtra("ceshiInfo");
        if (null!=ceshiInfo){
            byte[] productImg = ceshiInfo.getProduct_img();
            if (productImg != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(productImg, 0, productImg.length);
                product_img.setImageBitmap(bitmap);
            }
            product_title.setText(ceshiInfo.getProduct_title());
            product_details.setText(ceshiInfo.getProduct_details());
            //product_ph.setText(ceshiInfo.getProduct_ph());
            product_price.setText(ceshiInfo.getProduct_price1()+"");
        }
        //添加购物车
        findViewById(R.id.addCar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                new AlertDialog.Builder(ProductDetailsActivity.this)
                        .setTitle("确认是否加入到购物车？")
                        .setPositiveButton("确认", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                UserInfo userInfo = UserInfo.getsUserInfo();
                                if (userInfo!=null){
                                    int row = CarDbHelper.getInstance(ProductDetailsActivity.this).addCar(userInfo.getUsername(), ceshiInfo.getProduct_id(), ceshiInfo.getProduct_img(), ceshiInfo.getProduct_title(), ceshiInfo.getProduct_ph(),ceshiInfo.getProduct_price1(),ceshiInfo.getProduct_details());
                                    if(row>0){
                                        Toast.makeText(ProductDetailsActivity.this, "添加成功", Toast.LENGTH_SHORT).show();
                                        finish();
                                    }else {
                                        Toast.makeText(ProductDetailsActivity.this, "添加失败", Toast.LENGTH_SHORT).show();

                                    }

                                }
                            }
                        })
                        .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {

                            }
                        })
                        .show();







            }
        });

    }
}