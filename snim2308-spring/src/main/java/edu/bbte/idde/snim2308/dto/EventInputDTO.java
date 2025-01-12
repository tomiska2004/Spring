package edu.bbte.idde.snim2308.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class EventInputDTO {

    @NotBlank(message = "Title cannot be blank")
    @Size(max = 255, message = "Title length must not exceed 255 characters")
    private String title;

    @NotBlank(message = "Location cannot be blank")
    @Size(max = 255, message = "Location length must not exceed 255 characters")
    private String location;

    @NotNull(message = "Time cannot be null")
    private LocalDateTime time;

    @NotNull(message = "Online status cannot be null")
    private Boolean online;

    @NotNull(message = "Max participants cannot be null")
    private Integer maxParticipants;

    @NotNull(message = "User must not be null")
    private UserDTO user;
}


