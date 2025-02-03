package edu.bbte.idde.snim2308.repository;

import edu.bbte.idde.snim2308.model.CalendarModel;
import edu.bbte.idde.snim2308.model.Jog;
import edu.bbte.idde.snim2308.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface JogJpaRepository extends JpaRepository<Jog, Long> {
    Optional<Jog> findByToken(String token);
    Jog findByTokenAndActionType(String token, String actionType);
    Jog findJogByActionTypeIsContaining(String actionType);
}
