package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import java.util.List;

public interface EventServiceInterface {
    void addEvent(CalendarModel event)throws IllegalArgumentException;

    void deleteEventById(Long id) throws EventNotFoundException, IllegalArgumentException;

    List<CalendarModel> getAllEvents();

    CalendarModel getEventByTitle(String title) throws EventNotFoundException, IllegalArgumentException;

    void updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException, IllegalArgumentException;
}
