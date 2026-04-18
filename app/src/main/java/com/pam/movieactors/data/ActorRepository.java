package com.pam.movieactors.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class ActorRepository {

    private ActorDao actorDao;
    private LiveData<List<Actor>> allActors;

    public ActorRepository(Application application) {
        ActorDatabase database = ActorDatabase.getDatabase(application);
        actorDao = database.actorDao();
        allActors = actorDao.getAllActors();
    }

    public LiveData<List<Actor>> getAllActors() {
        return allActors;
    }

    public LiveData<Actor> getActorById(int actorId) {
        return actorDao.getActorById(actorId);
    }

    public void insert(Actor actor) {
        ActorDatabase.databaseWriteExecutor.execute(() -> {
            actorDao.insert(actor);
        });
    }

    public void update(Actor actor) {
        ActorDatabase.databaseWriteExecutor.execute(() -> {
            actorDao.update(actor);
        });
    }

    public void delete(Actor actor) {
        ActorDatabase.databaseWriteExecutor.execute(() -> {
            actorDao.delete(actor);
        });
    }
}