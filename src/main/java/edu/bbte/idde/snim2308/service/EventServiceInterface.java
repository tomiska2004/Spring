package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import java.util.List;

public interface EventServiceInterface {
    void addEvent(CalendarModel Event);

    void deleteEventById(Long id) throws EventNotFoundException;

    List<CalendarModel> getAllEvents();
    CalendarModel getEventByTitle(String title) throws EventNotFoundException;
    void updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException;
}
