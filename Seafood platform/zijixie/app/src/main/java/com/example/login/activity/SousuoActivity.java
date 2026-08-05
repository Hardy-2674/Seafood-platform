package com.example.login.activity;

import com.example.login.R;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.example.login.adapter.OrderListAdapter1;
import com.example.login.base.BaseActivity;
import com.example.login.db.OrderDbHelper;
import com.example.login.entity.OrderInfo;

import java.util.List;

public class SousuoActivity extends BaseActivity {
    private EditText sousuokuang;
    private OrderListAdapter1 mListAdapter1;
    private RecyclerView recyclerView;


    @Override
    protected int getLayoutResId() {
        return R.layout.activity_sousuo;
    }

    @Override
    protected void initViews() {
        sousuokuang = findViewById(R.id.sousuokuang);
    }

    @Override
    protected void setListener() {

        findViewById(R.id.sousuodianji).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String jiaoyan = sousuokuang.getText().toString();
                if (TextUtils.isEmpty(jiaoyan)) {
                    Toast.makeText(SousuoActivity.this, "校验码不能为空", Toast.LENGTH_SHORT).show();
                } else {
                    try {
                        int jiaoyanma = Integer.parseInt(jiaoyan);
                        // 假设 OrderDbHelper 有只接收一个 Context 参数的构造函数

                        List<OrderInfo> orderList = OrderDbHelper.getInstance(SousuoActivity.this).queryOrderByJiaoyanma(jiaoyanma);
                        Log.d("SousuoActivity", "查询到的订单列表大小: " + orderList.size());
                    } catch (NumberFormatException e) {
                        Toast.makeText(SousuoActivity.this, "校验码格式错误，请输入有效的数字", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        findViewById(R.id.toolbar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


    }

    @Override
    protected void initData() {

    }
}