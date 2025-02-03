package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.dataacc.exception.DataAccessException;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import java.util.List;
import java.util.Optional;

public interface EventServiceInterface {
    void addEvent(CalendarModel event) throws IllegalArgumentException, DataAccessException, EventNotFoundException;

    void deleteEventById(Long id) throws EventNotFoundException,
            IllegalArgumentException, ServiceException;

    List<CalendarModel> getAllEvents() throws DataAccessException;

    CalendarModel getEventByTitle(String title) throws EventNotFoundException,
            IllegalArgumentException, DataAccessException;

    void updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException,
            IllegalArgumentException, ServiceException;

    Optional<CalendarModel> getEventById(Long id) throws EventNotFoundException, DataAccessException;
}
