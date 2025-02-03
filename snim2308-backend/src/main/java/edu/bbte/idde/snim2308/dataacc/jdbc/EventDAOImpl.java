
package edu.bbte.idde.snim2308.dataacc.jdbc;

import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.dataacc.exception.DataAccessException;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;
public class EventDAOImpl implements EventDAO {
    private final DataSource dataSource;
    private static final Logger logger = LoggerFactory.getLogger(EventDAOImpl.class);

    public EventDAOImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void addEvent(CalendarModel event) throws DataAccessException, EventNotFoundException {
        String sql = "INSERT INTO events (title, location, time, online, max_participants, lastUpdatedAt) VALUES (?, ?, ?, ?, ?, ?)";
        logger.debug("Adding new event: {}", event);

        if(event.getLastUpdatedAt()!=null){
            throw new EventNotFoundException("nem szabad");
        }
        event.setLastUpdatedAt(LocalDateTime.now());
        logger.debug("Adding new event: {}",Timestamp.valueOf(event.getLastUpdatedAt()) );
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) { //emiatt lett 10002

            stmt.setString(1, event.getTitle());
            stmt.setString(2, event.getLocation());
            stmt.setTimestamp(3, Timestamp.valueOf(event.getTime()));
            stmt.setBoolean(4, event.isOnline());
            stmt.setInt(5, event.getMaxParticipants());
            stmt.setTimestamp(6,Timestamp.valueOf(event.getLastUpdatedAt()));
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    event.setId(generatedKeys.getLong(1));
                    logger.info("Event added with generated ID: {}", event.getId());

                }
            }

        } catch (SQLException e) {
            logger.error("Error adding event: {}", event, e);
            throw new DataAccessException("Error adding event: " + event, e);
        }
    }

    @Override
    public Optional<CalendarModel> getEventById(Long id) throws EventNotFoundException, DataAccessException {
        String sql = "SELECT * FROM events WHERE id = ?";
        logger.debug("Fetching event with ID: {}", id);

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                CalendarModel event = mapRowToEvent(rs);
                logger.info("Event found with ID: {}", id);
                return Optional.of(event);
            } else {
                logger.warn("Event not found with ID: {}", id);
                throw new EventNotFoundException("Event not found with ID: " + id);
            }

        } catch (SQLException e) {
            logger.error("Error fetching event by ID: {}", id);
            throw new DataAccessException("Error fetching event by ID: " + id, e);
        }
    }

    @Override
    public Optional<CalendarModel> getEventByTitle(String title) throws EventNotFoundException, DataAccessException {
        String sql = "SELECT * FROM events WHERE title = ?";
        logger.debug("Fetching event with title: {}", title);

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, title);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                CalendarModel event = mapRowToEvent(rs);
                logger.info("Event found with title: {}", title);
                return Optional.of(event);
            } else {
                logger.warn("Event not found with title: {}", title);
                throw new EventNotFoundException("Event not found with title: " + title);
            }

        } catch (SQLException e) {
            logger.error("Error fetching event by title: {}", title, e);
            throw new DataAccessException("Error fetching event by title: " + title, e);
        }
    }

    @Override
    public void deleteEventById(Long id) throws EventNotFoundException, DataAccessException {
        String sql = "DELETE FROM events WHERE id = ?";
        logger.debug("Deleting event with ID: {}", id);

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                logger.warn("No event found to delete with ID: {}", id);
                throw new EventNotFoundException("Event not found with ID: " + id);
            }
            logger.info("Event with ID: {} successfully deleted", id);

        } catch (SQLException e) {
            logger.error("Error deleting event with ID: {}", id, e);
            throw new DataAccessException("Error deleting event with ID: " + id, e);
        }
    }

    @Override
    public List<CalendarModel> getAllEvents() throws DataAccessException {
        List<CalendarModel> events = new ArrayList<>();
        String sql = "SELECT * FROM events";
        logger.debug("Fetching all events from the database");

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CalendarModel event = mapRowToEvent(rs);
                events.add(event);
            }
            logger.info("Successfully retrieved {} events from database", events.size());

        } catch (SQLException e) {
            logger.error("Error retrieving events from database", e);
            throw new DataAccessException("Error retrieving events from database", e);
        }
        return events;
    }

    @Override
    public void updateEvent(CalendarModel updatedEvent, Long id) throws EventNotFoundException, DataAccessException {
        String sql = "UPDATE events SET title = ?,"
                + " location = ?, time = ?, online = ?, max_participants = ?, lastUpdatedAt = ? WHERE id = ?";
        logger.debug("Updating event with ID: {}", id);
        if(updatedEvent.getLastUpdatedAt()!=null){
            throw new EventNotFoundException("nem szabad");
        }
        updatedEvent.setLastUpdatedAt(LocalDateTime.now());

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, updatedEvent.getTitle());
            stmt.setString(2, updatedEvent.getLocation());
            stmt.setTimestamp(3, Timestamp.valueOf(updatedEvent.getTime()));
            stmt.setBoolean(4, updatedEvent.isOnline());
            stmt.setInt(5, updatedEvent.getMaxParticipants());
            stmt.setTimestamp(6,Timestamp.valueOf(updatedEvent.getLastUpdatedAt()));
            stmt.setLong(7, id);

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                logger.warn("No event found to update with ID: {}", id);
                throw new EventNotFoundException("Event not found with ID: " + id);
            }
            logger.info("Event with ID: {} successfully updated", id);

        } catch (SQLException e) {
            logger.error("Error updating event with ID: {}", id, e);
            throw new DataAccessException("Error updating event with ID: " + id, e);
        }
    }

    private CalendarModel mapRowToEvent(ResultSet rs) throws SQLException {
        CalendarModel event = new CalendarModel(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("location"),
                rs.getTimestamp("time").toLocalDateTime(),
                rs.getBoolean("online"),
                rs.getInt("max_participants")
        );
        logger.debug("Mapped row to event: {}", event);
        return event;
    }
}
