package edu.bbte.idde.snim2308.repository;

import edu.bbte.idde.snim2308.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserJpaRepository extends JpaRepository<User, Long> {
}
