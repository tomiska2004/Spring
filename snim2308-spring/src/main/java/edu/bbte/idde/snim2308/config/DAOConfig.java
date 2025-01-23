package edu.bbte.idde.snim2308.config;

import edu.bbte.idde.snim2308.dataacc.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class DAOConfig {

    @Bean
    @Primary
    @Profile("inmemory")
    public EventDAO inMemoryEventDAO() {
        return new InMemoryEventDAO();
    }

    @Bean
    @Profile("jdbc")
    public EventDAO jdbcEventDAO(JdbcTemplate jdbcTemplate) {
        return new JdbcEventDAO(jdbcTemplate);
    }

    @Bean
    @Profile("jpa")
    public EventDAO jpaEventDAO(EventJpaRepository eventJpaRepository) {
        return new EventJpaRepositoryAdapter(eventJpaRepository);
    }
}