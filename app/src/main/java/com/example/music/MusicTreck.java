package com.example.music;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.Serializable;

enum Genre{
    POP,
    ROCK,
    METAL,
    COUNTRY,
    CLASSIC,
    RAP,
    ELECTRONIC,
    OTHER


}




public class MusicTreck implements Serializable {
    String name;
    String author;
    String album;
    int length;
    byte[] cover;
    int raiting;
    String URL;
    boolean e;
    Genre genre;
    long id;

    public MusicTreck(String name, String author, String album, int length, byte[] cover, int raiting,
                      String URL, boolean e, Genre genre, long id) {
        this.name = name;
        this.author = author;
        this.album = album;
        this.length = length;
        this.cover = cover;
        this.raiting = raiting;
        this.URL = URL;
        this.e = e;
        this.genre = genre;
        this.id = id;
    }

    String getGenre(){
        switch (genre){
            case POP: return "POP";
            case RAP: return "RAP";
            case ROCK: return "ROCK";
            case METAL: return "METAL";
            case OTHER: return "OTHER";
            case CLASSIC: return "CLASSIC";
            case COUNTRY: return "COUNTRY";
            case ELECTRONIC: return "ELECTRONIC";
            default: return "";

        }
    }

    Bitmap getCover(){
        return BitmapFactory.decodeByteArray(cover, 0, cover.length);

    }
}
