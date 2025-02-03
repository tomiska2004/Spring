package edu.bbte.idde.snim2308.dataacc;

import edu.bbte.idde.snim2308.dataacc.exception.DataAccessException;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import java.util.List;
import java.util.Optional;

public interface EventDAO {

    void addEvent(CalendarModel event) throws DataAccessException, EventNotFoundException;

    Optional<CalendarModel> getEventById(Long id) throws EventNotFoundException, DataAccessException;

    Optional<CalendarModel> getEventByTitle(String title) throws EventNotFoundException, DataAccessException;

    void deleteEventById(Long id) throws EventNotFoundException, DataAccessException;

    List<CalendarModel> getAllEvents() throws DataAccessException;

    void updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException, DataAccessException;

}
