package com.android.movie;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 注册
 */
public class RegisterAty extends AppCompatActivity {

    private EditText userName;
    private EditText pwd;
    private EditText confirm;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.aty_register);

        userName = findViewById(R.id.et_login_username);
        pwd = findViewById(R.id.et_login_pwd);
        confirm = findViewById(R.id.et_confirm_pwd);

        findViewById(R.id.btn_login).setOnClickListener(v -> {
            if (!TextUtils.isEmpty(userName.getText())
                    && !TextUtils.isEmpty(pwd.getText())
                    && !TextUtils.isEmpty(confirm.getText())) {

                if (pwd.getText().toString().equals(confirm.getText().toString())) {
                    LoginAty.userName = userName.getText().toString();
                    LoginAty.pwd = pwd.getText().toString();
                    finish();
                    Toast.makeText(RegisterAty.this, "注册成功", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(RegisterAty.this, "二次密码不一致", Toast.LENGTH_LONG).show();
                }
            } else {
                Toast.makeText(RegisterAty.this, "请输入账号密码", Toast.LENGTH_LONG).show();
            }
        });
    }
}
