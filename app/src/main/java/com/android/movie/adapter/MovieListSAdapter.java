package com.android.movie.adapter;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import com.android.movie.MovieInfoAty;
import com.android.movie.QueryAty;
import com.android.movie.R;
import com.android.movie.db.MovieModel;

import java.util.List;

public class MovieListSAdapter extends BaseAdapter {

    private List<MovieModel> lists;
    private QueryAty aty;

    public MovieListSAdapter(List<MovieModel> lists, QueryAty aty) {
        this.lists = lists;
        this.aty = aty;
    }

    @Override
    public int getCount() {
        return lists.size();
    }

    @Override
    public Object getItem(int position) {
        return lists.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = LayoutInflater.from(parent.getContext()).inflate(R.layout.aty_movie_list_rv_item, parent, false);

        TextView tvName = convertView.findViewById(R.id.tv_name);
        Button btnUpdate = convertView.findViewById(R.id.btn_update);

        tvName.setText("电影名称：" + lists.get(position).getMovie_name());
        btnUpdate.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putParcelable("model", lists.get(position));
            Intent intent = new Intent(aty, MovieInfoAty.class);
            intent.putExtras(bundle);
            aty.startActivity(intent);
        });

        return convertView;
    }
}
