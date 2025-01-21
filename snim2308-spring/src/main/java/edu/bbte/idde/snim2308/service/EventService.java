package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.exception.InvalidInputException;
import edu.bbte.idde.snim2308.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class EventService implements EventServiceInterface {

    private final EventDAO eventDAO;

    @Autowired
    public EventService(EventDAO eventDAO) {
        this.eventDAO = eventDAO;
    }

    @Override
    public CalendarModel addEvent(CalendarModel event) {
        validateTitle(event.getTitle());
        validateLocation(event.getLocation());
        validateTime(event.getTime());
        validateMaxParticipants(event.getMaxParticipants());
        if (event.getUser() == null) {
            throw new IllegalArgumentException("User must not be null");
        }

        CalendarModel newEvent = new CalendarModel(event.getTitle(), event.getLocation(),
                event.getTime(), event.isOnline(), event.getMaxParticipants(), event.getUser());
        eventDAO.save(newEvent);
        return newEvent;
    }

    @Override
    public List<CalendarModel> getAllEvents() {
        return eventDAO.findAll();
    }

    @Override
    public void deleteEventById(Long id) throws EventNotFoundException {
        validateId(id);
        if (!eventDAO.existsById(id)) {
            throw new EventNotFoundException("Event with ID " + id + " not found.");
        }
        eventDAO.deleteById(id);
    }

    @Override
    public CalendarModel updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException {
        validateEvent(updatedEvent);
        if (!eventDAO.existsById(id)) {
            throw new EventNotFoundException("Event with ID " + id + " not found.");
        }
        updatedEvent.setId(id);
        eventDAO.save(updatedEvent);
        return updatedEvent;
    }

    @Override
    public Optional<CalendarModel> getEventById(Long id) {
        return eventDAO.findById(id).or(() -> {
            throw new EventNotFoundException("Event with ID " + id + " not found.");
        });
    }

    @Override
    public List<CalendarModel> getEventsByUser(Long userId) {
        validateId(userId);
        List<CalendarModel> events = eventDAO.findByUserId(userId);
        return events != null ? events : Collections.emptyList();
    }


    @Override
    public Optional<CalendarModel> getEventByTitle(String title) {
        return eventDAO.findByTitle(title);
    }


    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new InvalidInputException("Event title cannot be empty.");
        }
    }

    private void validateLocation(String location) {
        if (location == null || location.isBlank()) {
            throw new InvalidInputException("Event location cannot be empty.");
        }
    }

    private void validateTime(LocalDateTime time) {
        if (time == null || time.isBefore(LocalDateTime.now())) {
            throw new InvalidInputException("Event time cannot be in the past.");
        }
    }

    private void validateMaxParticipants(Integer maxParticipants) {
        if (maxParticipants == null || maxParticipants <= 0) {
            throw new InvalidInputException("Max participants must be a positive number.");
        }
    }

    private void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidInputException("ID must be a positive number.");
        }
    }

    private void validateEvent(CalendarModel event) {
        if (event == null) {
            throw new InvalidInputException("Event cannot be null.");
        }
        validateTitle(event.getTitle());
        validateLocation(event.getLocation());
        validateTime(event.getTime());
        validateMaxParticipants(event.getMaxParticipants());
    }
}
