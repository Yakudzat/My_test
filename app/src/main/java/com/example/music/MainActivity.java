package com.example.music;

import android.Manifest;
import android.content.ContentUris;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements OnItemClickListener{
    ArrayList<MusicTreck> trecks;

    private static final int REQUEST_PERMISSION_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //Log.d("NIKITE", String.valueOf())
        if(checkPermission()){
            Toast.makeText(getApplicationContext(), "Ура, у нас есть доступ!",
                    Toast.LENGTH_SHORT).show();
            trecks = getAllMusic();
        }  else {
            requstPermission();
        }


        RecyclerView recyclerView = findViewById(R.id.list);
        TrackAdapter adapter = new TrackAdapter(this, trecks, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onItemClick(int position) {
//        String url = trecks.get(position).URL;
//        Intent i = new Intent(Intent.ACTION_VIEW);
//        i.setData(Uri.parse(url));
//        startActivity(i);

        Intent myIntent = new Intent(MainActivity.this, MainActivity2.class);
        myIntent.putExtra("trecks", trecks);
        myIntent.putExtra("position", position);
        startActivity(myIntent);
    }

    private boolean checkPermission(){
        return ContextCompat.checkSelfPermission(this,
                Manifest.permission.READ_MEDIA_AUDIO) == PackageManager.PERMISSION_GRANTED;

    }

    private void requstPermission(){
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.READ_MEDIA_AUDIO}, REQUEST_PERMISSION_CODE);


    }

    private ArrayList<MusicTreck> getAllMusic(){
        ArrayList<MusicTreck> trecks1 = new ArrayList<>();
        Uri collection = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        String[] projection = {
                MediaStore.Audio.Media.TITLE,
                MediaStore.Audio.Media.ARTIST,
                MediaStore.Audio.Media.ALBUM,
                MediaStore.Audio.Media.DURATION,
                MediaStore.Audio.Media.DATA,
                MediaStore.Audio.Media._ID

        };
        Cursor cursor = getContentResolver().query(
                collection,
                projection,
                null,
                null,
                null
        );
        if (cursor != null){
            while (cursor.moveToNext()){
                String title = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE));
                String artist = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST));
                String album = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM));
                long duration = cursor.getLong(cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DURATION));
               // String filePath = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DATA));


                long id = cursor.getLong(cursor.getColumnIndexOrThrow(MediaStore.Audio.Media._ID));
                Uri contentUri = ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, id);



                MediaMetadataRetriever retriever = new MediaMetadataRetriever();
                byte[] art = null;
                try {
                    AssetFileDescriptor afd  = getContentResolver().openAssetFileDescriptor(contentUri, "r");
                    art = retriever.getEmbeddedPicture();
                    afd.close();
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                //  retriever.setDataSource(filePath);
                Bitmap coverBitmap = null;
                if(art != null){
                    coverBitmap = BitmapFactory.decodeByteArray(art, 0, art.length);
                }
                else {
                    coverBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.screen);
                }
                try {
                    retriever.release();
                } catch (IOException e){
                    throw new RuntimeException(e);
                }

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                coverBitmap.compress(Bitmap.CompressFormat.PNG, 10, baos);
                byte[] b = {};
//                Log.d("MUSIC", "Title:" + title + ", Artist:" + artist +
 //                       ", Album: " + album + ", Duration: " + duration + ", filePath: " + filePath);
                MusicTreck newTreck = new MusicTreck(title, artist, album,(int) duration, b, 0, "", false, Genre.OTHER, id);
                trecks1.add(newTreck);
            }
            cursor.close();
        }
        return trecks1;
    }
}