package edu.bbte.idde.snim2308.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Entity
@Getter
@Setter
@Table(name = "events")
public class CalendarModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String location;
    private LocalDateTime time;
    private boolean online;
    private Integer maxParticipants;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User user;


    public CalendarModel() {
    }

    public CalendarModel(String title, String location, LocalDateTime time, boolean online, Integer maxParticipants) {
        this.title = title;
        this.location = location;
        this.time = time;
        this.online = online;
        this.maxParticipants = maxParticipants;
    }

    public CalendarModel(String title, String location,
                         LocalDateTime time, boolean online, Integer maxParticipants, User user) {
        this.title = title;
        this.location = location;
        this.time = time;
        this.online = online;
        this.maxParticipants = maxParticipants;
        this.user = user;
    }
}


