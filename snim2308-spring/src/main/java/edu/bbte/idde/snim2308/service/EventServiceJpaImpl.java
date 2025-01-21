package edu.bbte.idde.snim2308.service;

import edu.bbte.idde.snim2308.dataacc.EventJpaRepository;
import edu.bbte.idde.snim2308.exception.InvalidInputException;
import edu.bbte.idde.snim2308.model.CalendarModel;
import edu.bbte.idde.snim2308.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Profile("jpa")
public class EventServiceJpaImpl implements EventServiceInterface {
    private final EventJpaRepository eventJpaRepository;

    @Autowired
    public EventServiceJpaImpl(EventJpaRepository eventJpaRepository) {
        this.eventJpaRepository = eventJpaRepository;
    }

    @Override
    public CalendarModel addEvent(CalendarModel event) {
        validateEvent(event);
        return eventJpaRepository.save(event);
    }

    @Override
    public List<CalendarModel> getAllEvents() {
        return eventJpaRepository.findAll();
    }

    @Override
    public Optional<CalendarModel> getEventById(Long id) {
        return eventJpaRepository.findById(id);
    }

    @Override
    public void deleteEventById(Long id) {
        eventJpaRepository.deleteById(id);
    }

    @Override
    public Optional<CalendarModel> getEventByTitle(String title) {
        return eventJpaRepository.findByTitle(title);
    }

    @Override
    public CalendarModel updateEvent(CalendarModel updatedEvent, Long id) {
        validateEvent(updatedEvent);
        updatedEvent.setId(id);
        return eventJpaRepository.save(updatedEvent);
    }

    private void validateEvent(CalendarModel event) {
        if (event == null) {
            throw new InvalidInputException("Event cannot be null.");
        }

        validateTitle(event.getTitle());
        validateLocation(event.getLocation());
        validateTime(event.getTime());
        validateMaxParticipants(event.getMaxParticipants());
        validateUser(event.getUser());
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

    private void validateUser(User user) {
        if (user == null || user.getId() == null) {
            throw new InvalidInputException("Event must be associated with a valid user.");
        }
    }

    @Override
    public List<CalendarModel> getEventsByUser(Long userId) {
        return eventJpaRepository.findByUserId(userId);
    }


}
