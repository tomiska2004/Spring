package edu.bbte.idde.snim2308.controller;

import edu.bbte.idde.snim2308.dto.EventDTO;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;
import edu.bbte.idde.snim2308.mapper.EventMapper;
import edu.bbte.idde.snim2308.model.CalendarModel;
import edu.bbte.idde.snim2308.service.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;
    private final EventMapper eventMapper;

    @Autowired
    public EventController(EventService eventService, EventMapper eventMapper) {
        this.eventService = eventService;
        this.eventMapper = eventMapper;
    }

    @GetMapping
    public List<EventDTO> getAllEvents() {
        return eventService.getAllEvents()
                .stream()
                .map(eventMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventDTO> getEventById(@PathVariable Long id) {
        return eventService.getEventById(id)
                .map(eventMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EventNotFoundException("Event not found with ID: " + id));
    }

    @PostMapping
    public ResponseEntity<EventDTO> createEvent(@Valid @RequestBody EventDTO eventDTO) {
        CalendarModel event = eventMapper.toEntity(eventDTO);
        CalendarModel savedEvent = eventService.addEvent(event);
        return new ResponseEntity<>(eventMapper.toDTO(savedEvent), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventDTO> updateEvent(@PathVariable Long id, @Valid @RequestBody EventDTO eventDTO) {
        CalendarModel event = eventMapper.toEntity(eventDTO);
        CalendarModel updatedEvent = eventService.updateEvent(event, id);
        return ResponseEntity.ok(eventMapper.toDTO(updatedEvent));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteEventById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public CalendarModel getEventByTitle(@RequestParam String title) {
        return eventService.getEventByTitle(title)
                .orElseThrow(() -> new EventNotFoundException("Event with title '" + title + "' not found."));
    }

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<String> handleEventNotFoundException(EventNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
