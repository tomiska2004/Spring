package edu.bbte.idde.snim2308.controller;

import edu.bbte.idde.snim2308.dto.EventInputDTO;
import edu.bbte.idde.snim2308.dto.EventOutputDTO;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;
import edu.bbte.idde.snim2308.mapper.EventMapper;
import edu.bbte.idde.snim2308.model.CalendarModel;
import edu.bbte.idde.snim2308.service.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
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

    @GetMapping("/{id}")
    public ResponseEntity<EventOutputDTO> getEventById(@PathVariable Long id) {
        return eventService.getEventById(id)
                .map(eventMapper::toOutputDTO)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EventNotFoundException("Event not found with ID: " + id));
    }

    @PostMapping
    public ResponseEntity<EventOutputDTO> createEvent(@Valid @RequestBody EventInputDTO eventInputDTO) {
        CalendarModel event = eventMapper.toEntity(eventInputDTO);
        CalendarModel savedEvent = eventService.addEvent(event);
        return new ResponseEntity<>(eventMapper.toOutputDTO(savedEvent), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventOutputDTO> updateEvent(@PathVariable Long id,
                                                      @Valid @RequestBody EventInputDTO eventInputDTO) {
        CalendarModel event = eventMapper.toEntity(eventInputDTO);
        CalendarModel updatedEvent = eventService.updateEvent(event, id);
        return ResponseEntity.ok(eventMapper.toOutputDTO(updatedEvent));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteEventById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<EventOutputDTO>> searchEvents(@RequestParam(required = false) String title) {
        if (title != null) {
            List<EventOutputDTO> events = eventService.getEventByTitle(title)
                    .stream()
                    .map(eventMapper::toOutputDTO)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(events);
        }
        List<EventOutputDTO> allEvents = eventService.getAllEvents()
                .stream()
                .map(eventMapper::toOutputDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(allEvents);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new ConcurrentHashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errors.put(fieldName, message);
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<String> handleEventNotFoundException(EventNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
