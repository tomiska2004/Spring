package edu.bbte.idde.snim2308.model;

import java.time.LocalDateTime;
public class Event implements EventInterface {
    private String title;
    private String location;
    private LocalDateTime time;
    private boolean isOnline;
    private Integer maxParticipants;

    public Event(String title, String location, LocalDateTime time, boolean isOnline, Integer maxParticipants) {
        this.title = title;
        this.location = location;
        this.time = time;
        this.isOnline = isOnline;
        this.maxParticipants = maxParticipants;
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
        return isOnline;
    }

    public void setOnline(boolean online) {
        isOnline = online;
    }

    public Integer getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(Integer maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    @Override
    public String toString() {
        return "Event{" +
                "title='" + title + '\'' +
                ", location='" + location + '\'' +
                ", time=" + time +
                ", isOnline=" + isOnline +
                ", maxParticipants=" + maxParticipants +
                '}';
    }
}
