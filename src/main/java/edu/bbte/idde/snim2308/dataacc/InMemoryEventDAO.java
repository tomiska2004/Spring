package edu.bbte.idde.snim2308.dataacc;

import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class InMemoryEventDAO implements EventDAO {

    private final List<CalendarModel> events = new ArrayList<>();

    @Override
    public void addEvent(CalendarModel event) {
        events.add(event);
    }

    @Override
    public Optional<CalendarModel> getEventById(Long id) throws EventNotFoundException {
        return events.stream()
                .filter(event -> Objects.equals(event.getId(), id))
                .findFirst();
    }

    @Override
    public Optional<CalendarModel> getEventByTitle(String title) throws EventNotFoundException {
        return events.stream()
                .filter(event -> event.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    @Override
    public void deleteEventById(Long id) throws EventNotFoundException {
        Optional<CalendarModel> eventToDelete = getEventById(id);
        if (eventToDelete.isPresent()) {
            events.remove(eventToDelete.get());
        } else {
            throw new EventNotFoundException("Nem található esemény ezzel az ID-val: " + id);
        }
    }

    @Override
    public List<CalendarModel> getAllEvents() {
        return new ArrayList<>(events);
    }

    @Override
    public void updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException {
        deleteEventById(id);
        addEvent(updatedEvent);
    }
}
