package com.pam.movieactors;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.pam.movieactors.ui.ActorAdapter;
import com.pam.movieactors.ui.ActorDetailDialogFragment;
import com.pam.movieactors.viewmodel.ActorViewModel;

public class MainActivity extends AppCompatActivity {

    private ActorViewModel actorViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        ActorAdapter adapter = new ActorAdapter(actor -> {
            ActorDetailDialogFragment dialog = ActorDetailDialogFragment.newInstance(actor.getId());
            dialog.show(getSupportFragmentManager(), "ActorDetailDialog");
        });
        recyclerView.setAdapter(adapter);

        actorViewModel = new ViewModelProvider(this).get(ActorViewModel.class);
        actorViewModel.getAllActors().observe(this, adapter::setActors);

        FloatingActionButton fabAddActor = findViewById(R.id.fab_add_actor);
        fabAddActor.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CreateEditActivity.class);
            startActivity(intent);
        });
    }
}