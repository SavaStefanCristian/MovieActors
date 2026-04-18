package com.pam.movieactors;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.pam.movieactors.data.Actor;
import com.pam.movieactors.viewmodel.ActorViewModel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public class CreateEditActivity extends AppCompatActivity {

    public static final String EXTRA_ACTOR_ID = "extra_actor_id";

    private ActorViewModel actorViewModel;
    private int currentActorId = -1; // -1 means we are creating a new actor
    private String currentImagePath = null;
    private Uri selectedImageUri = null;

    private ImageView inputImageActor;
    private TextInputEditText editName, editCountry, editBirthday, editShortDesc, editFullDesc, editWebsite;

    private final ActivityResultLauncher<String> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    Glide.with(this).load(uri).into(inputImageActor);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_edit);

        MaterialToolbar toolbar = findViewById(R.id.toolbar_create_edit);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        actorViewModel = new ViewModelProvider(this).get(ActorViewModel.class);

        inputImageActor = findViewById(R.id.input_image_actor);
        editName = findViewById(R.id.input_name);
        editCountry = findViewById(R.id.input_country);
        editBirthday = findViewById(R.id.input_birthday);
        editShortDesc = findViewById(R.id.input_short_desc);
        editFullDesc = findViewById(R.id.input_full_desc);
        editWebsite = findViewById(R.id.input_website);
        MaterialCardView cardImagePicker = findViewById(R.id.card_image_picker);
        MaterialButton btnSave = findViewById(R.id.btn_save_actor);

        cardImagePicker.setOnClickListener(v -> imagePickerLauncher.launch("image/*"));

        if (getIntent().hasExtra(EXTRA_ACTOR_ID)) {
            currentActorId = getIntent().getIntExtra(EXTRA_ACTOR_ID, -1);
            getSupportActionBar().setTitle("Edit Actor");
            loadActorData(currentActorId);
        } else {
            getSupportActionBar().setTitle("Add New Actor");
        }

        toolbar.setNavigationOnClickListener(v -> finish());

        btnSave.setOnClickListener(v -> saveActor());
    }

    private void loadActorData(int id) {
        actorViewModel.getActorById(id).observe(this, actor -> {
            if (actor != null) {
                editName.setText(actor.getName());
                editCountry.setText(actor.getCountry());
                editBirthday.setText(actor.getBirthday());
                editShortDesc.setText(actor.getShortDescription());
                editFullDesc.setText(actor.getFullDescription());
                editWebsite.setText(actor.getWebsiteUrl());
                currentImagePath = actor.getImagePath();

                Glide.with(this)
                        .load(currentImagePath)
                        .placeholder(R.drawable.ic_placeholder)
                        .error(R.drawable.ic_placeholder)
                        .into(inputImageActor);
            }
        });
    }

    private void saveActor() {
        String name = editName.getText() != null ? editName.getText().toString().trim() : "";
        String country = editCountry.getText() != null ? editCountry.getText().toString().trim() : "";
        String birthday = editBirthday.getText() != null ? editBirthday.getText().toString().trim() : "";
        String shortDesc = editShortDesc.getText() != null ? editShortDesc.getText().toString().trim() : "";
        String fullDesc = editFullDesc.getText() != null ? editFullDesc.getText().toString().trim() : "";
        String website = editWebsite.getText() != null ? editWebsite.getText().toString().trim() : "";

        if (name.isEmpty()) {
            Toast.makeText(this, "Name is required", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedImageUri != null) {
            currentImagePath = copyImageToInternalStorage(selectedImageUri);
        }

        Actor actor = new Actor(name, country, birthday, shortDesc, fullDesc, website, currentImagePath);

        if (currentActorId == -1) {
            actorViewModel.insert(actor);
            Toast.makeText(this, "Actor added", Toast.LENGTH_SHORT).show();
        } else {
            actor.setId(currentActorId);
            actorViewModel.update(actor);
            Toast.makeText(this, "Actor updated", Toast.LENGTH_SHORT).show();
        }

        finish();
    }

    private String copyImageToInternalStorage(Uri uri) {
        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            if (inputStream == null) return null;

            String fileName = "actor_image_" + System.currentTimeMillis() + ".jpg";
            File file = new File(getFilesDir(), fileName);
            OutputStream outputStream = new FileOutputStream(file);

            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }

            outputStream.flush();
            outputStream.close();
            inputStream.close();

            return file.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}