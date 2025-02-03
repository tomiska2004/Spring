
package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.dataacc.exception.DataAccessException;
import edu.bbte.idde.snim2308.dataacc.factory.DAOFactory;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class EventService implements EventServiceInterface {
    private static final Logger logger = LoggerFactory.getLogger(EventService.class);
    private final EventDAO eventDAO;

    public EventService() {
        this.eventDAO = DAOFactory.getInstance().createEventDAO();
    }

    public EventService(EventDAO eventDAO) {
        this.eventDAO = eventDAO;
    }

    @Override
    public void addEvent(CalendarModel event) throws DataAccessException, EventNotFoundException {
        validateTitle(event.getTitle());
        validateLocation(event.getLocation());
        validateTime(event.getTime());
        validateMaxParticipants(event.getMaxParticipants());
        CalendarModel events = new CalendarModel(event.getTitle(), event.getLocation(),
                event.getTime(), event.isOnline(), event.getMaxParticipants());
        logger.debug("Trying to add event: {}", event);
        eventDAO.addEvent(events);
        logger.info("Event added successfully: {}", event);
    }

    @Override
    public List<CalendarModel> getAllEvents() throws DataAccessException {
        logger.debug("Fetching all events");
        List<CalendarModel> events = eventDAO.getAllEvents();
        logger.info("Fetched {} events", events.size());
        return events;
    }

    @Override
    public void deleteEventById(Long id) throws EventNotFoundException,
            IllegalArgumentException, ServiceException {
        validateId(id);
        logger.debug("Attempting to delete event with ID: {}", id);
        try {
            eventDAO.deleteEventById(id);
            logger.info("Event with ID {} deleted successfully", id);
        } catch (EventNotFoundException e) {
            logger.warn("Event with ID {} not found", id);
            throw e;
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to update event with ID: " + id, e);
        }
    }

    @Override
    public void updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException,
            IllegalArgumentException, ServiceException {
        logger.debug("Attempting to update event with ID {}: {}", id, updatedEvent);

        try {
            validateEvent(updatedEvent);
            eventDAO.updateEvent(updatedEvent, id);
            logger.info("Event with ID {} successfully updated: {}", id, updatedEvent);
        } catch (IllegalArgumentException e) {
            logger.warn("Validation failed for event with ID {}: {}", id, e.getMessage());
            throw e;
        } catch (EventNotFoundException e) {
            logger.warn("Event with ID {} not found, cannot update.", id);
            throw e;
        } catch (DataAccessException e) {
            logger.warn("Data access problem. {}", id);
            throw new ServiceException("Failed to update event with ID: " + id, e);
        }
    }

    @Override
    public Optional<CalendarModel> getEventById(Long id) throws EventNotFoundException, DataAccessException {
        Optional<CalendarModel> event = eventDAO.getEventById(id);
        if (event.isEmpty()) {
            throw new EventNotFoundException("Event with ID " + id + " not found");
        }
        return event;
    }

    @Override
    public CalendarModel getEventByTitle(String title) throws EventNotFoundException,
            IllegalArgumentException, DataAccessException {
        validateTitle(title);
        logger.debug("Searching for event with title: {}", title);
        CalendarModel event = eventDAO.getEventByTitle(title)
                .orElseThrow(() -> new EventNotFoundException("No event found with title: " + title));
        logger.info("Event found: {}", event);
        return event;
    }

    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Az esemény címe nem lehet üres.");
        }
    }

    private void validateLocation(String location) {
        if (location == null || location.isBlank()) {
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
