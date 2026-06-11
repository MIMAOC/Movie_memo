package com.android.movie;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

import com.android.movie.db.DbHelper;
import com.bumptech.glide.Glide;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class MainAty extends AppCompatActivity {

    private DbHelper dbHelper;

    private TextView tvName;
    private TextView et_username;
    private TextView et_tel;
    private Button btn_add;
    private Button btn_query;
    private ImageView tv_product_info;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.aty_main_insert_movie);

        dbHelper = new DbHelper(this);
        tvName = findViewById(R.id.tv_name);
        tvName.setText(LoginAty.userName + "  ，欢迎你 - 电影录入系统");

        tv_product_info = findViewById(R.id.tv_product_info);
        requestQQData("https://api.dzzui.com/api/qqname?qq=843711147" +
                "");

        et_username = findViewById(R.id.et_username);
        et_tel = findViewById(R.id.et_tel);
        btn_add = findViewById(R.id.btn_add);
        btn_query = findViewById(R.id.btn_query);


        btn_add.setOnClickListener(v -> add());
        btn_query.setOnClickListener(v -> {
            Intent intent = new Intent(this, QueryAty.class);
            startActivity(intent);
        });

    }


    private void add() {
        String name, phone;
        SQLiteDatabase db;
        ContentValues values;

        name = et_username.getText().toString();
        phone = et_tel.getText().toString();

        // 获取可读写SQLiteDatabse对象
        db = dbHelper.getWritableDatabase();
        // 创建ContentValues对象
        values = new ContentValues();
        values.put("movie_name", name);
        values.put("film_director", phone);
        db.insert("information", null, values);
        Toast.makeText(this, "电影信息已添加", Toast.LENGTH_SHORT).show();
        //db.close();
    }

    @SuppressLint("HandlerLeak")
    Handler handler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case 0:
                    String qqData = msg.obj.toString();
                    try {
                        JSONObject jsonObject = new JSONObject(qqData);
                        Log.e("fk", jsonObject.getString("imgurl"));

                        Glide.with(MainAty.this).load(jsonObject.getString("imgurl")).into(tv_product_info);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                    break;
            }
        }
    };

    public void requestQQData(final String urlString) {
        new Thread(() -> {
            try {
                URL url = new URL(urlString);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(6000);
                connection.setReadTimeout(6000);
                connection.connect();
                if (connection.getResponseCode() == 200) {
                    InputStream inputStream = connection.getInputStream();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                    String line;
                    StringBuilder builder = new StringBuilder();
                    while ((line = reader.readLine()) != null) {
                        builder.append(line);
                    }
                    reader.close();
                    String result = builder.toString();
                    Message msg = new Message();
                    msg.what = 0;
                    msg.obj = result;
                    handler.sendMessage(msg);
                }
            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

}
