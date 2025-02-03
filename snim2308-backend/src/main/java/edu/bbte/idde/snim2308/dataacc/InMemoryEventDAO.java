package edu.bbte.idde.snim2308.dataacc;

import edu.bbte.idde.snim2308.dataacc.exception.DataAccessException;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.time.LocalDateTime;

public class InMemoryEventDAO implements EventDAO {

    private final List<CalendarModel> events = new ArrayList<>();
    private static final Logger logger = LoggerFactory.getLogger(InMemoryEventDAO.class);

    @Override
    public void addEvent(CalendarModel event) throws DataAccessException {
        logger.debug("Adding new event: {}", event);
        event.setLastUpdatedAt(LocalDateTime.now());
        System.out.println(LocalDateTime.now());
        try {
            events.add(event);
            logger.info("Event added with ID: {}", event.getId());
        } catch (IllegalArgumentException e) {
            logger.error("Error adding event: {}", event, e);
            throw new DataAccessException("Error adding event", e);
        }
    }

    @Override
    public Optional<CalendarModel> getEventById(Long id) throws EventNotFoundException, DataAccessException {
        logger.debug("Fetching event with ID: {}", id);
        try {
            Optional<CalendarModel> event = events.stream()
                    .filter(e -> Objects.equals(e.getId(), id))
                    .findFirst();

            if (event.isPresent()) {
                logger.info("Event found with ID: {}", id);
                return event;
            } else {
                logger.warn("Event not found with ID: {}", id);
                throw new EventNotFoundException("Event not found with ID: " + id);
            }
        } catch (IllegalArgumentException e) {
            logger.error("Error fetching event with ID: {}", id, e);
            throw new DataAccessException("Error fetching event with ID: " + id, e);
        }
    }

    @Override
    public Optional<CalendarModel> getEventByTitle(String title) throws EventNotFoundException, DataAccessException {
        logger.debug("Fetching event with title: {}", title);
        try {
            Optional<CalendarModel> event = events.stream()
                    .filter(e -> e.getTitle().equalsIgnoreCase(title))
                    .findFirst();

            if (event.isPresent()) {
                logger.info("Event found with title: {}", title);
                return event;
            } else {
                logger.warn("Event not found with title: {}", title);
                throw new EventNotFoundException("Event not found with title: " + title);
            }
        } catch (IllegalArgumentException e) {
            logger.error("Error fetching event with title: {}", title, e);
            throw new DataAccessException("Error fetching event with title: " + title, e);
        }
    }

    @Override
    public void deleteEventById(Long id) throws EventNotFoundException, DataAccessException {
        logger.debug("Deleting event with ID: {}", id);
        try {
            Optional<CalendarModel> eventToDelete = getEventById(id);

            if (eventToDelete.isPresent()) {
                events.remove(eventToDelete.get());
                logger.info("Event with ID: {} successfully deleted", id);
            } else {
                logger.warn("Attempted to delete non-existent event with ID: {}", id);
                throw new EventNotFoundException("Event not found with ID: " + id);
            }
        } catch (ClassCastException e) {
            logger.error("Error deleting event with ID: {}", id, e);
            throw new DataAccessException("Error deleting event with ID: " + id, e);
        }
    }

    @Override
    public List<CalendarModel> getAllEvents() throws DataAccessException {
        logger.debug("Retrieving all events");
        try {
            logger.info("Retrieved {} events", events.size());
            return new ArrayList<>(events);
        } catch (ClassCastException e) {
            logger.error("Error retrieving all events", e);
            throw new DataAccessException("Error retrieving all events", e);
        }
    }

    @Override
    public void updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException, DataAccessException {
        logger.debug("Updating event with ID: {}", id);
        try {
            deleteEventById(id);
            updatedEvent.setLastUpdatedAt(LocalDateTime.now());
            addEvent(updatedEvent);
            logger.info("Event with ID: {} successfully updated", id);
        } catch (DataAccessException e) {
            logger.error("Error updating event with ID: {}", id, e);
            throw new DataAccessException("Error updating event with ID: " + id, e);
        }
    }


}