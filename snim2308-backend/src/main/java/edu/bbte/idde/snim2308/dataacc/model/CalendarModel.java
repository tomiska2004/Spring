package edu.bbte.idde.snim2308.dataacc.model;


import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

public class CalendarModel extends BaseEntity {
    private static final AtomicInteger idGenerator = new AtomicInteger(0);
    private Long id;
    private String title;
    private String location;
    private LocalDateTime time;
    private boolean online;
    private Integer maxParticipants;
    private LocalDateTime lastUpdatedAt;

    public LocalDateTime getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    public void setLastUpdatedAt(LocalDateTime lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public CalendarModel() {
        super();
    }

    public CalendarModel(Long id, String title, String location, LocalDateTime time,
                         boolean online, Integer maxParticipants, LocalDateTime lastUpdatedAt) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.time = time;
        this.online = online;
        this.maxParticipants = maxParticipants;
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public CalendarModel(String title, String location, LocalDateTime time, boolean isOnline, Integer maxParticipants) {
        super();
        this.id = (long) idGenerator.incrementAndGet();
        this.title = title;
        this.location = location;
        this.time = time;
        this.online = isOnline;
        this.maxParticipants = maxParticipants;
    }

    public CalendarModel(Long id, String title,
                         String location, LocalDateTime time, boolean isOnline, Integer maxParticipants) {
        this(title, location, time, isOnline, maxParticipants);
        this.id = id;
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public boolean isOnline() {
        return online;
    }

    public void setOnline(boolean onlinee) {
        online = onlinee;
    }

    public Integer getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(Integer maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    @Override
    public String toString() {
        return "Event{"
                + "id=" + id
                + ", title='" + title + '\''
                + ", location='" + location + '\''
                + ", time=" + time
                + ", isOnline=" + online
                + ", maxParticipants=" + maxParticipants
                + '}';
    }
}
