package com.pam.movieactors.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ActorDao {

    @Insert
    void insert(Actor actor);

    @Update
    void update(Actor actor);

    @Delete
    void delete(Actor actor);

    @Query("SELECT * FROM actor_table ORDER BY name ASC")
    LiveData<List<Actor>> getAllActors();

    @Query("SELECT * FROM actor_table WHERE id = :actorId")
    LiveData<Actor> getActorById(int actorId);
}