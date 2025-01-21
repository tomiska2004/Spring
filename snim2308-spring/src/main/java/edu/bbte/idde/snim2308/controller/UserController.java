package edu.bbte.idde.snim2308.controller;

import edu.bbte.idde.snim2308.dto.EventInputDTO;
import edu.bbte.idde.snim2308.dto.EventOutputDTO;
import edu.bbte.idde.snim2308.dto.UserDTO;
import edu.bbte.idde.snim2308.dto.UserInputDTO;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;
import edu.bbte.idde.snim2308.mapper.EventMapper;
import edu.bbte.idde.snim2308.mapper.UserMapper;
import edu.bbte.idde.snim2308.model.CalendarModel;
import edu.bbte.idde.snim2308.model.User;
import edu.bbte.idde.snim2308.service.EventService;
import edu.bbte.idde.snim2308.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final EventService eventService;
    private final EventMapper eventMapper;
    private final UserMapper userMapper;

    @Autowired
    public UserController(UserService userService, EventService eventService,
                          EventMapper eventMapper, UserMapper userMapper) {
        this.userService = userService;
        this.eventService = eventService;
        this.eventMapper = eventMapper;
        this.userMapper = userMapper;
    }

    @PostMapping
    public ResponseEntity<UserDTO> addUser(@RequestBody @Valid UserInputDTO userInputDTO) {
        User user = userMapper.toEntity(userInputDTO);
        User savedUser = userService.addUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(userMapper.toDTO(savedUser));
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> userDTOs = userService.getAllUsers().stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(userDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(user -> ResponseEntity.ok(userMapper.toDTO(user)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id) {
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/events")
    public ResponseEntity<List<EventOutputDTO>> getEventsByUserId(@PathVariable Long id) {
        List<EventOutputDTO> userEvents = eventService.getEventsByUser(id)
                .stream()
                .map(eventMapper::toOutputDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(userEvents);
    }

    @PostMapping("/{id}/events")
    public ResponseEntity<EventOutputDTO> addEventToUser(@PathVariable Long id,
                                                         @RequestBody @Valid EventInputDTO eventInputDTO) {
        return userService.getUserById(id).map(user -> {
            CalendarModel event = eventMapper.toEntity(eventInputDTO);
            event.setUser(user);  // Az eseményhez beállítjuk a felhasználót
            CalendarModel savedEvent = eventService.addEvent(event);
            return new ResponseEntity<>(eventMapper.toOutputDTO(savedEvent), HttpStatus.CREATED);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{userId}/events/{eventId}")
    public ResponseEntity<Void> deleteEventFromUser(@PathVariable Long userId,
                                                    @PathVariable Long eventId) {
        boolean userExists = userService.getUserById(userId).isPresent();
        if (!userExists) {
            return ResponseEntity.notFound().build();
        }
        try {
            eventService.deleteEventById(eventId);
        } catch (EventNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.noContent().build();
    }
}
