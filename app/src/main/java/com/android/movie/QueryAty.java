package com.android.movie;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.android.movie.adapter.MovieListSAdapter;
import com.android.movie.db.DbHelper;
import com.android.movie.db.MovieModel;

import java.util.ArrayList;

public class QueryAty extends AppCompatActivity {

    DbHelper dbHelper;
    private ListView rv_book_list;

    private BroadcastReceiver changeModuleReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            queryData();
        }
    };

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.aty_query_movie);

        IntentFilter filter = new IntentFilter("com.android.movie.ACTION_CHANGE_DATA");
        registerReceiver(changeModuleReceiver, filter);

        dbHelper = new DbHelper(this);
        rv_book_list = findViewById(R.id.rv_list);

        queryData();
    }


    private void queryData() {
        ArrayList<MovieModel> list = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("information", null, null, null, null,
                null, null);

        while (cursor.moveToNext()) {
            MovieModel movieModel = new MovieModel();
            movieModel.set_id(cursor.getInt(0));
            movieModel.setMovie_name(cursor.getString(1));
            movieModel.setFilm_director(cursor.getString(2));
            list.add(movieModel);
        }
        cursor.close();
        //db.close();

        rv_book_list.setAdapter(new MovieListSAdapter(list, this));
    }
}
