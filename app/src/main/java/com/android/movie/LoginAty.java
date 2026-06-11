package com.android.movie;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 登录按钮
 */
public class LoginAty extends AppCompatActivity {

    //用户名
    public static String userName;
    //密码
    public static String pwd;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.aty_login);

        //用户名控件
        EditText userNameRef = findViewById(R.id.et_login_username);
        //密码控件
        EditText pwdRef = findViewById(R.id.et_login_pwd);

        //登录按钮
        findViewById(R.id.btn_login).setOnClickListener(v -> {

            if (!TextUtils.isEmpty(userNameRef.getText()) && !TextUtils.isEmpty(pwdRef.getText())) {
                if (String.valueOf(userNameRef.getText()).equals(userName) && String.valueOf(pwdRef.getText()).equals(pwd)) {
                    Intent intent = new Intent(LoginAty.this, MainAty.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(LoginAty.this, "若无账号，请注册", Toast.LENGTH_LONG).show();
                }
            } else {
                Toast.makeText(LoginAty.this, "请输入账号密码", Toast.LENGTH_LONG).show();
            }
        });

        //注册按钮
        findViewById(R.id.txt_login_register).setOnClickListener(v -> {
            Intent intent = new Intent(LoginAty.this, RegisterAty.class);
            startActivity(intent);
        });
    }
}
