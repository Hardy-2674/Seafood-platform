package com.example.login.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import com.example.login.R;
import com.example.login.db.UserDbHelper;
import com.example.login.entity.UserInfo;

public class RegisterActivity extends AppCompatActivity {

    private EditText et_username;
    private EditText et_password;
    private int quanxian;

    //    private SharedPreferences mSharedPreferences;
    private CheckBox[][] checkBoxes = new CheckBox[1][2];


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
//        //获取mSharedPreferences
//        mSharedPreferences = getSharedPreferences("user", MODE_PRIVATE);

        //初始化控件
        et_password = findViewById(R.id.et_password);
        et_username = findViewById(R.id.et_username);
        checkBoxes[0][0] = findViewById(R.id.shangjiazhuce);
        checkBoxes[0][1] = findViewById(R.id.yonghuzhuce);
        //返回
        findViewById(R.id.toolbar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                finish();
            }
        });


        //点击注册
        findViewById(R.id.register).setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                for (int i = 0; i < 1; i++) {
                    for (int j = 0; j < 2; j++) {
                        if(checkBoxes[i][j].isChecked())
                        {
                            quanxian=j;
                        }
                    }
                }


                String username = et_username.getText().toString();
                String password = et_password.getText().toString();

                if (TextUtils.isEmpty(username) && TextUtils.isEmpty(password)) {
                    Toast.makeText(RegisterActivity.this, "请输入用户名和密码", Toast.LENGTH_SHORT).show();
                } else {
//                    SharedPreferences.Editor edit = mSharedPreferences.edit();
//                    edit.putString("username", username);
//                    edit.putString("password", password);

                    int row = UserDbHelper.getInstance(RegisterActivity.this).register(username, password, "暂无~~~", quanxian);
                    if (row > 0) {
                        UserInfo login = UserDbHelper.getInstance(RegisterActivity.this).login(username);
                        if (username.equals(login.getUsername()) && password.equals(login.getPassword())) {

                            Toast.makeText(RegisterActivity.this, "注册成功 请登录", Toast.LENGTH_SHORT).show();
                            finish();
                        }
                    }

                }
            }
        });
    }
}