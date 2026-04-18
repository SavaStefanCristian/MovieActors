package com.pam.movieactors.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Actor.class}, version = 2, exportSchema = false)
public abstract class ActorDatabase extends RoomDatabase {

    public abstract ActorDao actorDao();

    private static volatile ActorDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;

    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static ActorDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (ActorDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    ActorDatabase.class, "actor_database")
                            .fallbackToDestructiveMigration(false)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}