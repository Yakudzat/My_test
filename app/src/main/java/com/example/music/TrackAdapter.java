package com.example.music;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

interface OnItemClickListener{
    void onItemClick(int position);
    ;
}

public class TrackAdapter extends RecyclerView.Adapter<TrackAdapter.ViewHolder> {
    private final LayoutInflater inflater;
    private final List<MusicTreck> trecks;
    private OnItemClickListener listener;

    TrackAdapter(Context context, List<MusicTreck> trecks,  OnItemClickListener listener){
        this.trecks = trecks;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    @NonNull
    @Override
    public TrackAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.list_item, parent, false);
        return new ViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull TrackAdapter.ViewHolder holder, int position) {
        MusicTreck treck = trecks.get(position);
        holder.nameView.setText(treck.name);
        holder.authoreView.setText(treck.author);
        holder.eView.setVisibility((treck.e ? View.VISIBLE : View.INVISIBLE));
        String minutes = String.valueOf(treck.length / 60);
        String seconds = String.valueOf(treck.length % 60);
        if(seconds.length() == 1){
            seconds = "0" + seconds;
        }
        holder.lengytView.setText(minutes + ':' + seconds);
        holder.coverView.setImageBitmap(treck.getCover());
    }


    @Override
    public int getItemCount() {
        return trecks.size();
    }

    public static  class  ViewHolder extends RecyclerView.ViewHolder{
        final ImageView coverView;
        final TextView nameView, authoreView, eView, lengytView;

        ViewHolder(View view, final OnItemClickListener listener){
            super(view);
            coverView = view.findViewById(R.id.imageViewTrack);
            nameView = view.findViewById(R.id.textViewTrackName);
            authoreView = view.findViewById(R.id.textViewTrackAuthorName);
            eView = view.findViewById(R.id.textViewE);
            lengytView = view.findViewById(R.id.textViewLenght);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (listener != null && getAdapterPosition() != RecyclerView.NO_POSITION){
                        listener.onItemClick(getAdapterPosition());
                    }
                }
            });
        }

    }
}
