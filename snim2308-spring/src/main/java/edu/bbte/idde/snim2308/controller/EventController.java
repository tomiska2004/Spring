package edu.bbte.idde.snim2308.controller;

import edu.bbte.idde.snim2308.dto.EventInputDTO;
import edu.bbte.idde.snim2308.dto.EventOutputDTO;
import edu.bbte.idde.snim2308.exception.*;
import edu.bbte.idde.snim2308.mapper.EventMapper;
import edu.bbte.idde.snim2308.model.CalendarModel;
import edu.bbte.idde.snim2308.model.Jog;
import edu.bbte.idde.snim2308.repository.JogJpaRepository;
import edu.bbte.idde.snim2308.service.EventService;
import edu.bbte.idde.snim2308.service.JogService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;
    private final EventMapper eventMapper;
    private final JogService jogService;

    @Autowired
    public EventController(EventService eventService, EventMapper eventMapper) {
        this.eventService = eventService;
        this.eventMapper = eventMapper;
        this.jogService=new JogService(new JogJpaRepository() {
            @Override
            public Optional<Jog> findByToken(String token) {
                return Optional.empty();
            }

            @Override
            public Jog findByTokenAndActionType(String token, String actionType) {
                return null;
            }

            @Override
            public Jog findJogByActionTypeIsContaining(String actionType) {
                return null;
            }

            @Override
            public void flush() {

            }

            @Override
            public <S extends Jog> S saveAndFlush(S entity) {
                return null;
            }

            @Override
            public <S extends Jog> List<S> saveAllAndFlush(Iterable<S> entities) {
                return null;
            }

            @Override
            public void deleteAllInBatch(Iterable<Jog> entities) {

            }

            @Override
            public void deleteAllByIdInBatch(Iterable<Long> longs) {

            }

            @Override
            public void deleteAllInBatch() {

            }

            @Override
            public Jog getOne(Long aLong) {
                return null;
            }

            @Override
            public Jog getById(Long aLong) {
                return null;
            }

            @Override
            public Jog getReferenceById(Long aLong) {
                return null;
            }

            @Override
            public <S extends Jog> List<S> findAll(Example<S> example) {
                return null;
            }

            @Override
            public <S extends Jog> List<S> findAll(Example<S> example, Sort sort) {
                return null;
            }

            @Override
            public <S extends Jog> List<S> saveAll(Iterable<S> entities) {
                return null;
            }

            @Override
            public List<Jog> findAll() {
                return null;
            }

            @Override
            public List<Jog> findAllById(Iterable<Long> longs) {
                return null;
            }

            @Override
            public <S extends Jog> S save(S entity) {
                return null;
            }

            @Override
            public Optional<Jog> findById(Long aLong) {
                return Optional.empty();
            }

            @Override
            public boolean existsById(Long aLong) {
                return false;
            }

            @Override
            public long count() {
                return 0;
            }

            @Override
            public void deleteById(Long aLong) {

            }

            @Override
            public void delete(Jog entity) {

            }

            @Override
            public void deleteAllById(Iterable<? extends Long> longs) {

            }

            @Override
            public void deleteAll(Iterable<? extends Jog> entities) {

            }

            @Override
            public void deleteAll() {

            }

            @Override
            public List<Jog> findAll(Sort sort) {
                return null;
            }

            @Override
            public Page<Jog> findAll(Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Jog> Optional<S> findOne(Example<S> example) {
                return Optional.empty();
            }

            @Override
            public <S extends Jog> Page<S> findAll(Example<S> example, Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Jog> long count(Example<S> example) {
                return 0;
            }

            @Override
            public <S extends Jog> boolean exists(Example<S> example) {
                return false;
            }

            @Override
            public <S extends Jog, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
                return null;
            }
        });
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventOutputDTO> getEventById(@PathVariable Long id) {
        return eventService.getEventById(id)
                .map(eventMapper::toOutputDTO)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EventNotFoundException("Event not found with ID: " + id));
    }

    @PostMapping
    public ResponseEntity<EventOutputDTO> createEvent(@Valid @RequestBody EventInputDTO eventInputDTO, @RequestHeader(required = false) String token) {
        if(token ==null){
            throw new NoTokenException("no header token");
            //return new ResponseEntity<>(errors, HttpStatus.UNAUTHORIZED);
        }
        Optional<Jog> tok=jogService.getJogByToken(token);
        Jog lehet=jogService.findByTokenAndActionType(token,"write");
        if(lehet==null){
            throw new NoMethod("nem lehet");
        }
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

    public ResponseEntity<List<EventOutputDTO>> searchEvents(@RequestParam(required = false) String title, @RequestHeader(required = false) String token) {
        if(token ==null){
            throw new NoTokenException("no header token");
            //return new ResponseEntity<>(errors, HttpStatus.UNAUTHORIZED);
        }
        Optional<Jog> tok=jogService.getJogByToken(token);
        Jog lehet=jogService.findByTokenAndActionType(token,"read");
        if(lehet==null){
            throw new NoMethod("nem lehet");
        }
        //if(tok.getActionType())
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

    @ExceptionHandler(NoTokenException.class)
    public ResponseEntity<String> handleEventNotFoundException(NoTokenException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ex.getMessage());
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
    @ExceptionHandler(NoMethod.class)
    public ResponseEntity<String> handleEventNotFoundException(NoMethod ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ex.getMessage());
    }

}
