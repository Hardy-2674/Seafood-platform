package com.example.login.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;

import com.example.login.R;
import com.example.login.db.UserDbHelper;
import com.example.login.entity.UserInfo;

public class LoginActivity extends AppCompatActivity {
    private EditText et_username;
    private EditText et_password;
    private SharedPreferences mSharedPreferences;
    private CheckBox checkbox;
    private CheckBox[][] checkBoxes = new CheckBox[1][2];
    private int quanxian;
    private boolean is_login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        et_username = findViewById(R.id.et_username);
        et_password = findViewById(R.id.et_password);
        checkbox = findViewById(R.id.checkbox);
        checkBoxes[0][0] = findViewById(R.id.shangjia);
        checkBoxes[0][1] = findViewById(R.id.yonghu);
        //获取mSharedPreferences
        mSharedPreferences = getSharedPreferences("user", MODE_PRIVATE);

//是否勾选了记住密码
        is_login = mSharedPreferences.getBoolean("is_login", false);
        if (is_login) {
            String username = mSharedPreferences.getString("username", null);
            String password = mSharedPreferences.getString("password", null);
            et_username.setText(username);
            et_password.setText(password);
            checkbox.setChecked(true);
        }
        //点击注册
        findViewById(R.id.register).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //跳转到注册页面
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.login).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                for (int i = 0; i < 1; i++) {
                    for (int j = 0; j < 2; j++) {
                        if (checkBoxes[i][j].isChecked()) {
                            quanxian = j;
                        }
                    }
                }
                Integer quanxianceshi=quanxian;
                String username = et_username.getText().toString();
                String password = et_password.getText().toString();
                if (TextUtils.isEmpty(username) && (TextUtils.isEmpty(password))) {
                    Toast.makeText(LoginActivity.this, "请输入用户名和密码", Toast.LENGTH_SHORT).show();
                } else {
//                    String name = mSharedPreferences.getString("username", null);
//                    String pwd = mSharedPreferences.getString("password", null);
                    UserInfo login = UserDbHelper.getInstance(LoginActivity.this).login(username);
                    if (login != null) {
                        if (username.equals(login.getUsername()) && password.equals(login.getPassword())) {
                            if(quanxianceshi.equals(login.getQuanxian())) {
                                SharedPreferences.Editor edit = mSharedPreferences.edit();
                                edit.putBoolean("is_login", is_login);
                                edit.putString("username", username);
                                edit.putString("password", password);
                                //一定要提交这句话不能少
                                edit.commit();

                                //保存用户名密码
                                UserInfo.setsUserInfo(login);

                                //登录成功
                                if (quanxian == 1) {
                                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                                    startActivity(intent);
                                    finish();
                                } else if (quanxian == 0) {
                                    Intent intent = new Intent(LoginActivity.this, MainShangjiaActivity.class);
                                    startActivity(intent);
                                    finish();
                                }
                            }else {
                                Toast.makeText(LoginActivity.this, "用户名没有权限", Toast.LENGTH_SHORT).show();
                            }
                        } else {

                            Toast.makeText(LoginActivity.this, "用户名和密码错误", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(LoginActivity.this, "该账号尚未注册", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        //checkbox点击事件
        checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                is_login = isChecked;

            }
        });

    }
}

