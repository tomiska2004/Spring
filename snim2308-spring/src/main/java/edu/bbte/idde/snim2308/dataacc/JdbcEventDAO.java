package edu.bbte.idde.snim2308.dataacc;

import edu.bbte.idde.snim2308.model.CalendarModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class JdbcEventDAO implements EventDAO {

    private final JdbcTemplate jdbcTemplate;

    public JdbcEventDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<CalendarModel> EVENT_ROW_MAPPER = new RowMapper<>() {
        @Override
        public CalendarModel mapRow(ResultSet rs, int rowNum) throws SQLException {
            CalendarModel event = new CalendarModel();
            event.setId(rs.getLong("id"));
            event.setTitle(rs.getString("title"));
            event.setLocation(rs.getString("location"));

            LocalDateTime time = rs.getTimestamp("time").toLocalDateTime();
            event.setTime(time);

            event.setOnline(rs.getBoolean("online"));

            event.setMaxParticipants(rs.getInt("max_participants"));

            return event;
        }
    };

    @Override
    public <S extends CalendarModel> S save(S entity) {
        if (entity.getId() == null) {
            String sql =
                    "INSERT INTO events (title, location, time, online,"
                            +
                            " max_participants, user_id) VALUES (?, ?, ?, ?, ?, ?)";
            jdbcTemplate.update(sql,
                    entity.getTitle(),
                    entity.getLocation(),
                    java.sql.Timestamp.valueOf(entity.getTime()),
                    entity.isOnline(),
                    entity.getMaxParticipants(),
                    entity.getUser() != null ? entity.getUser().getId() : null);
            return entity;
        } else {
            String sql = "UPDATE events SET title = ?, location = ?, time = ?, online = ?,"
                    + " max_participants = ?, user_id = ? WHERE id = ?";
            jdbcTemplate.update(sql,
                    entity.getTitle(),
                    entity.getLocation(),
                    java.sql.Timestamp.valueOf(entity.getTime()),
                    entity.isOnline(),
                    entity.getMaxParticipants(),
                    entity.getUser() != null ? entity.getUser().getId() : null,
                    entity.getId());
            return entity;
        }
    }

    @Override
    public List<CalendarModel> findAll() {
        String sql = "SELECT * FROM events";
        return jdbcTemplate.query(sql, EVENT_ROW_MAPPER);
    }

    @Override
    public Optional<CalendarModel> findById(Long id) {
        String sql = "SELECT * FROM events WHERE id = ?";
        List<CalendarModel> results = jdbcTemplate.query(sql, new Object[]{id}, EVENT_ROW_MAPPER);
        return results.stream().findFirst();
    }

    @Override
    public Optional<CalendarModel> findByTitle(String title) {
        String sql = "SELECT * FROM events WHERE title = ?";
        List<CalendarModel> results = jdbcTemplate.query(sql, new Object[]{title}, EVENT_ROW_MAPPER);
        return results.stream().findFirst();
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM events WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public boolean existsById(Long id) {
        String sql = "SELECT COUNT(*) FROM events WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
        return count != null && count > 0;
    }

    @Override
    public List<CalendarModel> findByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID must not be null");
        }

        String sql = "SELECT * FROM events WHERE user_id = ?";
        return jdbcTemplate.query(sql, new Object[]{userId}, EVENT_ROW_MAPPER);
    }

}
