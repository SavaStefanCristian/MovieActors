package com.pam.movieactors.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.pam.movieactors.R;
import com.pam.movieactors.data.Actor;

import java.util.ArrayList;
import java.util.List;

public class ActorAdapter extends RecyclerView.Adapter<ActorAdapter.ActorViewHolder> {

    private List<Actor> actors = new ArrayList<>();
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Actor actor);
    }

    public ActorAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setActors(List<Actor> actors) {
        this.actors = actors;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ActorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_actor, parent, false);
        return new ActorViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ActorViewHolder holder, int position) {
        Actor currentActor = actors.get(position);
        holder.textViewName.setText(currentActor.getName());
        holder.textViewCountry.setText(currentActor.getCountry());

        Glide.with(holder.itemView.getContext())
                .load(currentActor.getImagePath())
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_placeholder)
                .into(holder.imageViewActor);
    }

    @Override
    public int getItemCount() {
        return actors.size();
    }

    public class ActorViewHolder extends RecyclerView.ViewHolder {
        private ImageView imageViewActor;
        private TextView textViewName;
        private TextView textViewCountry;

        public ActorViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewActor = itemView.findViewById(R.id.image_actor);
            textViewName = itemView.findViewById(R.id.text_actor_name);
            textViewCountry = itemView.findViewById(R.id.text_actor_country);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (listener != null && position != RecyclerView.NO_POSITION) {
                    listener.onItemClick(actors.get(position));
                }
            });
        }
    }
}