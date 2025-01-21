package edu.bbte.idde.snim2308.dataacc;

import edu.bbte.idde.snim2308.model.CalendarModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventJpaRepository extends JpaRepository<CalendarModel, Long> {
    Optional<CalendarModel> findByTitle(String title);

    @Query("SELECT e FROM CalendarModel e WHERE e.user.id = :userId")
    List<CalendarModel> findByUserId(@Param("userId") Long userId);
}


