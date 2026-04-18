package com.pam.movieactors.ui;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;
import com.pam.movieactors.ActorDetailActivity;
import com.pam.movieactors.R;
import com.pam.movieactors.viewmodel.ActorViewModel;

public class ActorDetailDialogFragment extends DialogFragment {

    private static final String ARG_ACTOR_ID = "actor_id";
    private int actorId;
    private ActorViewModel actorViewModel;

    public static ActorDetailDialogFragment newInstance(int actorId) {
        ActorDetailDialogFragment fragment = new ActorDetailDialogFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_ACTOR_ID, actorId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            actorId = getArguments().getInt(ARG_ACTOR_ID);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            getDialog().getWindow().requestFeature(Window.FEATURE_NO_TITLE);
        }
        return inflater.inflate(R.layout.dialog_actor_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageButton btnBack = view.findViewById(R.id.btn_back);
        MaterialButton btnMore = view.findViewById(R.id.btn_more);
        ImageView imageActor = view.findViewById(R.id.dialog_image_actor);
        TextView textName = view.findViewById(R.id.dialog_text_name);
        TextView textCountry = view.findViewById(R.id.dialog_text_country);
        TextView textShortDesc = view.findViewById(R.id.dialog_text_short_desc);

        btnBack.setOnClickListener(v -> dismiss());

        btnMore.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), ActorDetailActivity.class);
            intent.putExtra(ActorDetailActivity.EXTRA_ACTOR_ID, actorId);
            startActivity(intent);
        });

        actorViewModel = new ViewModelProvider(this).get(ActorViewModel.class);
        actorViewModel.getActorById(actorId).observe(getViewLifecycleOwner(), actor -> {
            if (actor != null) {
                textName.setText(actor.getName());
                textCountry.setText(actor.getCountry());
                textShortDesc.setText(actor.getShortDescription());

                Glide.with(this)
                        .load(actor.getImagePath())
                        .placeholder(R.drawable.ic_placeholder)
                        .error(R.drawable.ic_placeholder)
                        .into(imageActor);
            } else {
                dismiss();
            }

        });
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && dialog.getWindow() != null) {
            int width = (int)(getResources().getDisplayMetrics().widthPixels * 0.85);
            dialog.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }
}