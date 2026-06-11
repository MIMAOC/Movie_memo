package com.android.movie.db;

import android.os.Parcel;
import android.os.Parcelable;

public class MovieModel implements Parcelable {

    private int _id;
    private String movie_name;
    private String film_director;

    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public String getMovie_name() {
        return movie_name;
    }

    public void setMovie_name(String movie_name) {
        this.movie_name = movie_name;
    }

    public String getFilm_director() {
        return film_director;
    }

    public void setFilm_director(String film_director) {
        this.film_director = film_director;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this._id);
        dest.writeString(this.movie_name);
        dest.writeString(this.film_director);
    }

    public void readFromParcel(Parcel source) {
        this._id = source.readInt();
        this.movie_name = source.readString();
        this.film_director = source.readString();
    }

    public MovieModel() {
    }

    protected MovieModel(Parcel in) {
        this._id = in.readInt();
        this.movie_name = in.readString();
        this.film_director = in.readString();
    }

    public static final Creator<MovieModel> CREATOR = new Creator<MovieModel>() {
        @Override
        public MovieModel createFromParcel(Parcel source) {
            return new MovieModel(source);
        }

        @Override
        public MovieModel[] newArray(int size) {
            return new MovieModel[size];
        }
    };
}
