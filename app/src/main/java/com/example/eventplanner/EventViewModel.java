package com.example.eventplanner;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.*;
import java.util.List;
import java.util.concurrent.Executors;

public class EventViewModel extends AndroidViewModel {
    private final EventRepository repository;
    private final LiveData<List<Event>> upcomingEvents;
    private final MutableLiveData<Event> selectedEvent = new MutableLiveData<>();

    public EventViewModel(@NonNull Application application) {
        super(application);
        repository = new EventRepository(application);
        upcomingEvents = repository.getUpcomingEvents();
    }

    public LiveData<List<Event>> getUpcomingEvents() { return upcomingEvents; }
    public void insert(Event event) { repository.insert(event); }
    public void update(Event event) { repository.update(event); }
    public void delete(Event event) { repository.delete(event); }
    public LiveData<Event> getSelectedEvent() { return selectedEvent; }

    public void loadEventById(int id) {
        Executors.newSingleThreadExecutor().execute(() -> {
            Event event = repository.getEventById(id);
            selectedEvent.postValue(event);
        });
    }
}