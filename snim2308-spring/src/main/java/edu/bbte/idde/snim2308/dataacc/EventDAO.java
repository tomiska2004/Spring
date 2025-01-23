package edu.bbte.idde.snim2308.dataacc;

import edu.bbte.idde.snim2308.model.CalendarModel;
import java.util.List;
import java.util.Optional;

public interface EventDAO {
    <S extends CalendarModel> S save(S entity);

    List<CalendarModel> findAll();

    Optional<CalendarModel> findById(Long id);

    Optional<CalendarModel> findByTitle(String title);

    void deleteById(Long id);

    boolean existsById(Long id);

    List<CalendarModel> findByUserId(Long userId);
}
