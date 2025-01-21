package edu.bbte.idde.snim2308.dataacc;

import edu.bbte.idde.snim2308.model.CalendarModel;

import java.util.List;
import java.util.Optional;

public class EventJpaRepositoryAdapter implements EventDAO {

    private final EventJpaRepository eventJpaRepository;

    public EventJpaRepositoryAdapter(EventJpaRepository eventJpaRepository) {
        this.eventJpaRepository = eventJpaRepository;
    }

    @Override
    public <S extends CalendarModel> S save(S entity) {
        return eventJpaRepository.save(entity);
    }

    @Override
    public List<CalendarModel> findAll() {
        return eventJpaRepository.findAll();
    }

    @Override
    public Optional<CalendarModel> findById(Long id) {
        return eventJpaRepository.findById(id);
    }

    @Override
    public Optional<CalendarModel> findByTitle(String title) {
        return eventJpaRepository.findByTitle(title);
    }

    @Override
    public void deleteById(Long id) {
        eventJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return eventJpaRepository.existsById(id);
    }

    @Override
    public List<CalendarModel> findByUserId(Long userId) {
        return eventJpaRepository.findByUserId(userId);
    }
}
