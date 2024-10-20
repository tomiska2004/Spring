package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import edu.bbte.idde.snim2308.model.Event;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EventService implements EventServiceInterface{
    private final List<Event> events;
    private String title, location;
    private boolean isOnline;
    public EventService() {
        this.events = new ArrayList<>();
    }

    public void addEvent(String title,String location,boolean isOnline){
        LocalDateTime currentDateTime = LocalDateTime.now();
        Event event=new Event(title,location,currentDateTime,isOnline,200);
        events.add(event);
    }
    public Optional<Event> getEventByTitle(String title) throws EventNotFoundException {
        Optional<Event> event = events.stream()
                .filter(e -> e.getTitle().equalsIgnoreCase(title))
                .findFirst();

        if (event.isEmpty()) {
            throw new EventNotFoundException("Esemény nem található a megadott címmel: " + title);
        }

        return event;
    }

    public void deleteEventByTitle(String title) throws EventNotFoundException {
        Optional<Event> eventToDelete = getEventByTitle(title);
        if (eventToDelete.isPresent()) {
            events.remove(eventToDelete.get());
        } else {
            throw new EventNotFoundException("Nem található esemény ezzel a címmel: " + title);
        }
    }

    public List<Event> getAllEvents() {
        return events;
    }
}
