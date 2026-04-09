package com.example.eventplanner;

import android.app.Application;
import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EventRepository {
    private final EventDao eventDao;
    private final ExecutorService executor;

    public EventRepository(Application application) {
        EventDatabase db = EventDatabase.getInstance(application);
        eventDao = db.eventDao();
        executor = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<Event>> getUpcomingEvents() {
        return eventDao.getUpcomingEvents(System.currentTimeMillis());
    }

    public void insert(Event event) { executor.execute(() -> eventDao.insert(event)); }
    public void update(Event event) { executor.execute(() -> eventDao.update(event)); }
    public void delete(Event event) { executor.execute(() -> eventDao.delete(event)); }

    public Event getEventById(int id) { return eventDao.getEventById(id); }
}