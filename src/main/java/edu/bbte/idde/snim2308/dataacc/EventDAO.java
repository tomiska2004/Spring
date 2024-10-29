package edu.bbte.idde.snim2308.dataacc;

import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import java.util.List;
import java.util.Optional;

public interface EventDAO {

    void addEvent(CalendarModel event);

    Optional<CalendarModel> getEventById(Long id) throws EventNotFoundException;

    Optional<CalendarModel> getEventByTitle(String title) throws EventNotFoundException;

    void deleteEventById(Long id) throws EventNotFoundException;

    List<CalendarModel> getAllEvents();

    void updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException;

}
