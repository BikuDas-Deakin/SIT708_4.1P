package com.example.eventplanner;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import java.util.List;

@Dao
public interface EventDao {
    @Insert
    void insert(Event event);

    @Update
    void update(Event event);

    @Delete
    void delete(Event event);

    @Query("SELECT * FROM events WHERE dateTimeMillis >= :nowMillis ORDER BY dateTimeMillis ASC")
    LiveData<List<Event>> getUpcomingEvents(long nowMillis);

    @Query("SELECT * FROM events WHERE id = :id LIMIT 1")
    Event getEventById(int id);
}