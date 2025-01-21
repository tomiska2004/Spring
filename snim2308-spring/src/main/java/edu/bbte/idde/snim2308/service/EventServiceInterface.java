package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import java.util.List;
import java.util.Optional;

public interface EventServiceInterface {

    CalendarModel addEvent(CalendarModel event);

    void deleteEventById(Long id) throws EventNotFoundException;

    List<CalendarModel> getAllEvents();

    Optional<CalendarModel> getEventByTitle(String title);


    CalendarModel updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException;

    Optional<CalendarModel> getEventById(Long id) throws EventNotFoundException;

    List<CalendarModel> getEventsByUser(Long userId);
}
