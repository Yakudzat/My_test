package com.example.music;

import android.content.ContentUris;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {
    TextView TreckName, genreName, albumName, groupName;
    ImageView cover, prevBtn, nextBtn, playBtn;
    int position = 0;

    MediaPlayer mediaPlayer = new MediaPlayer();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        Intent inten = getIntent();
        ArrayList<MusicTreck> trecks = (ArrayList<MusicTreck>) inten.getSerializableExtra("trecks");
        position = inten.getIntExtra("position", 0);
        albumName = findViewById(R.id.albumName);
        TreckName = findViewById(R.id.treckName);
        genreName = findViewById(R.id.genreName);
        groupName = findViewById(R.id.groupName);
        cover = findViewById(R.id.cover);
        prevBtn = findViewById(R.id.prevButton);
        nextBtn = findViewById(R.id.nextButton);
        playBtn = findViewById(R.id.playButton);

        prevBtn.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                position -= 1;
                if (position < 0){
                    position = trecks.size()-1;
                }

                fillLoyaut(position, trecks);
                mediaPlayer.stop();
            }
        });

        nextBtn.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                position += 1;
                position %= trecks.size();
                fillLoyaut(position, trecks);
                mediaPlayer.stop();

            }
        });

        fillLoyaut(position, trecks);
    }

    void fillLoyaut(int position, ArrayList<MusicTreck> trecks){
        MusicTreck myTreck = trecks.get(position);
        albumName.setText("Альбом " + "«" + myTreck.album + "»");
        TreckName.setText(myTreck.name);
        groupName.setText(myTreck.author);
        genreName.setText(myTreck.author);
        cover.setImageBitmap(myTreck.getCover());
        Uri audioUri = ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, myTreck.id);
        try{
            mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mediaPlayer.setDataSource(getApplicationContext(), audioUri);
            mediaPlayer.prepare();
            mediaPlayer.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}