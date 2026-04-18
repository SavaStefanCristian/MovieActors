package com.pam.movieactors.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.pam.movieactors.data.Actor;
import com.pam.movieactors.data.ActorRepository;

import java.util.List;

public class ActorViewModel extends AndroidViewModel {

    private ActorRepository repository;
    private LiveData<List<Actor>> allActors;

    public ActorViewModel(@NonNull Application application) {
        super(application);
        repository = new ActorRepository(application);
        allActors = repository.getAllActors();
    }

    public LiveData<List<Actor>> getAllActors() {
        return allActors;
    }

    public LiveData<Actor> getActorById(int actorId) {
        return repository.getActorById(actorId);
    }

    public void insert(Actor actor) {
        repository.insert(actor);
    }

    public void update(Actor actor) {
        repository.update(actor);
    }

    public void delete(Actor actor) {
        repository.delete(actor);
    }
}