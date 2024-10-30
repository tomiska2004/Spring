package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.dataacc.InMemoryEventDAO;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import java.time.LocalDateTime;
import java.util.List;

public class EventService implements EventServiceInterface {
    private final InMemoryEventDAO eventDAO;

    public EventService(InMemoryEventDAO eventDAO) {
        this.eventDAO = eventDAO;
    }

    public void addEvent(CalendarModel Event){
        validateTitle(Event.getTitle());
        validateLocation(Event.getLocation());
        validateTime(Event.getTime());
        validateMaxParticipants(Event.getMaxParticipants());

        CalendarModel event = new CalendarModel(Event.getTitle(), Event.getLocation(), Event.getTime(), Event.isOnline(), Event.getMaxParticipants());
        eventDAO.addEvent(event);
    }

    public List<CalendarModel> getAllEvents() {
        return eventDAO.getAllEvents();
    }

    public CalendarModel getEventById(Long id) throws EventNotFoundException {
        validateId(id);

        return eventDAO.getEventById(id).orElseThrow(() -> new EventNotFoundException("Esemény nem található ezzel az ID-val: " + id));
    }

    public void deleteEventById(Long id) throws EventNotFoundException {
        validateId(id);

        eventDAO.deleteEventById(id);
    }

    public void updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException {
        validateEvent(updatedEvent);

        eventDAO.updateEvent(updatedEvent,id);
    }

    public CalendarModel getEventByTitle(String title) throws EventNotFoundException {
        validateTitle(title);

        return eventDAO.getEventByTitle(title).orElseThrow(() -> new EventNotFoundException("Esemény nem található ezzel a címmel: " + title));
    }


    private void validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Az esemény címe nem lehet üres.");
        }
    }

    private void validateLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Az esemény helyszíne nem lehet üres.");
        }
    }

    private void validateTime(LocalDateTime time) {
        if (time == null || time.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Az esemény időpontja nem lehet múltbeli.");
        }
    }

    private void validateMaxParticipants(Integer maxParticipants) {
        if (maxParticipants == null || maxParticipants <= 0) {
            throw new IllegalArgumentException("A résztvevők száma pozitív egész szám kell legyen.");
        }
    }

    private void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Az ID pozitív egész szám kell legyen.");
        }
    }

    private void validateEvent(CalendarModel event) {
        if (event == null) {
            throw new IllegalArgumentException("Az esemény nem lehet null.");
        }
        validateTitle(event.getTitle());
        validateLocation(event.getLocation());
        validateTime(event.getTime());
        validateMaxParticipants(event.getMaxParticipants());
    }

}
