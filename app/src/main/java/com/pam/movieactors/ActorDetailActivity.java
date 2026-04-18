package com.pam.movieactors;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.pam.movieactors.data.Actor;
import com.pam.movieactors.viewmodel.ActorViewModel;

public class ActorDetailActivity extends AppCompatActivity {

    public static final String EXTRA_ACTOR_ID = "extra_actor_id";

    private ActorViewModel actorViewModel;
    private Actor currentActor;

    private ImageView imageActor;
    private TextView textName, textCountryBirthday, textShortDesc, textFullDesc;
    private Button btnWebsite, btnDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actor_detail);

        MaterialToolbar toolbar = findViewById(R.id.toolbar_detail);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        imageActor = findViewById(R.id.detail_image_actor);
        textName = findViewById(R.id.detail_text_name);
        textCountryBirthday = findViewById(R.id.detail_text_country_birthday);
        textShortDesc = findViewById(R.id.detail_text_short_desc);
        textFullDesc = findViewById(R.id.detail_text_full_desc);
        btnWebsite = findViewById(R.id.btn_website);
        btnDelete = findViewById(R.id.btn_delete);

        int actorId = getIntent().getIntExtra(EXTRA_ACTOR_ID, -1);
        if (actorId == -1) {
            finish();
            return;
        }

        actorViewModel = new ViewModelProvider(this).get(ActorViewModel.class);
        actorViewModel.getActorById(actorId).observe(this, actor -> {
            if (actor != null) {
                currentActor = actor;
                populateUI(actor);
            }
        });

        btnWebsite.setOnClickListener(v -> {
            if (currentActor != null && currentActor.getWebsiteUrl() != null && !currentActor.getWebsiteUrl().isEmpty()) {
                Intent intent = new Intent(this, WebViewActivity.class);
                intent.putExtra(WebViewActivity.EXTRA_URL, currentActor.getWebsiteUrl());
                startActivity(intent);
            }
        });

        btnDelete.setOnClickListener(v -> showDeleteConfirmationDialog());
    }

    private void populateUI(Actor actor) {
        textName.setText(actor.getName());
        String countryBirthday = actor.getCountry() + " • Born: " + actor.getBirthday();
        textCountryBirthday.setText(countryBirthday);
        textShortDesc.setText(actor.getShortDescription());
        textFullDesc.setText(actor.getFullDescription());

        Glide.with(this)
                .load(actor.getImagePath())
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_placeholder)
                .into(imageActor);
    }

    private void showDeleteConfirmationDialog() {
        if (currentActor == null) return;

        new MaterialAlertDialogBuilder(this)
                .setTitle("Delete Actor")
                .setMessage("Are you sure you want to delete '" + currentActor.getName() + "' from the list?")
                .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                .setPositiveButton("Delete", (dialog, which) -> {
                    actorViewModel.delete(currentActor);
                    finish();
                })
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_actor_detail, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        } else if (item.getItemId() == R.id.action_edit) {
            if (currentActor != null) {
                Intent intent = new Intent(this, CreateEditActivity.class);
                intent.putExtra(CreateEditActivity.EXTRA_ACTOR_ID, currentActor.getId());
                startActivity(intent);
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}