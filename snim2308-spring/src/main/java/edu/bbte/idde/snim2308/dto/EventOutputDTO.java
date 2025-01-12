package edu.bbte.idde.snim2308.dto;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class EventOutputDTO {
    private Long id;
    private String title;
    private String location;
    private LocalDateTime time;
    private Boolean online;
    private Integer maxParticipants;
}
