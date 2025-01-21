package edu.bbte.idde.snim2308.dataacc;

import edu.bbte.idde.snim2308.model.CalendarModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryEventDAO implements EventDAO {
    private final Map<Long, CalendarModel> events = new ConcurrentHashMap<>();

    private long nextId = 1;

    @Override
    public <S extends CalendarModel> S save(S entity) {
        if (entity.getId() == null) {
            entity.setId(nextId++);
        }
        events.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public List<CalendarModel> findAll() {
        return new ArrayList<>(events.values());
    }

    @Override
    public Optional<CalendarModel> findById(Long id) {
        return Optional.ofNullable(events.get(id));
    }

    @Override
    public Optional<CalendarModel> findByTitle(String title) {
        return events.values().stream()
                .filter(event -> event.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    @Override
    public void deleteById(Long id) {
        events.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return events.containsKey(id);
    }

    @Override
    public List<CalendarModel> findByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID must not be null");
        }

        List<CalendarModel> results = new ArrayList<>();
        for (CalendarModel event : events.values()) {
            if (event.getUser() != null && userId.equals(event.getUser().getId())) {
                results.add(event);
            }
        }
        return results;
    }

}
