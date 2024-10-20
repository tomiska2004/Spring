package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.exception.EventNotFoundException;
import edu.bbte.idde.snim2308.model.Event;
import java.util.List;
import java.util.Optional;

public interface EventServiceInterface {
    void addEvent(String title, String location, boolean isOnline);
    List<Event> getAllEvents();
    Optional<Event> getEventByTitle(String title) throws EventNotFoundException;
    void deleteEventByTitle(String title) throws EventNotFoundException;
}
