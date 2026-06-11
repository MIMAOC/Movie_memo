package com.android.movie;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.movie.db.DbHelper;
import com.android.movie.db.MovieModel;

public class MovieInfoAty extends AppCompatActivity {


    DbHelper dbHelper;

    private EditText mEtName;
    private EditText mEtPhone;
    private Button btn_update;
    private Button btn_del;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.aty_movie_info);

        dbHelper = new DbHelper(this);

        mEtName = findViewById(R.id.et_username);
        mEtPhone = findViewById(R.id.et_tel);
        btn_update = findViewById(R.id.btn_update);
        btn_del = findViewById(R.id.btn_del);

        MovieModel model = getIntent().getParcelableExtra("model");
        mEtName.setText(model.getMovie_name());
        mEtPhone.setText(model.getFilm_director());

        btn_update.setOnClickListener(v -> {
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put("movie_name", mEtName.getText().toString());
            values.put("film_director", mEtPhone.getText().toString());
            db.update("information", values, "_id=?", new String[]{String.valueOf(model.get_id())});
            db.close();
            sendBroadcast(new Intent("com.android.movie.ACTION_CHANGE_DATA"));
            finish();
        });


        btn_del.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("您要删除" + model.getMovie_name() + "电影数据吗");
            builder.setPositiveButton("确定", (dialog, which) -> {
                SQLiteDatabase db = dbHelper.getWritableDatabase();
                db.delete("information", "_id=?", new String[]{String.valueOf(model.get_id())});
                db.close();
                dialog.dismiss();
                sendBroadcast(new Intent("com.android.movie.ACTION_CHANGE_DATA"));
                finish();
            });
            builder.setNegativeButton("取消", (dialog, which) -> dialog.dismiss());
            builder.create().show();
        });
    }
}
