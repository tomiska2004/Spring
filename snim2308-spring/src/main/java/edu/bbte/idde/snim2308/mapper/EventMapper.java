package edu.bbte.idde.snim2308.mapper;

import edu.bbte.idde.snim2308.dto.EventInputDTO;
import edu.bbte.idde.snim2308.dto.EventOutputDTO;
import edu.bbte.idde.snim2308.model.CalendarModel;
import edu.bbte.idde.snim2308.model.User;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    public CalendarModel toEntity(EventInputDTO dto) {
        CalendarModel event = new CalendarModel();
        event.setTitle(dto.getTitle());
        event.setLocation(dto.getLocation());
        event.setTime(dto.getTime());
        event.setOnline(dto.getOnline());
        event.setMaxParticipants(dto.getMaxParticipants());

        User user = new User();
        user.setId(dto.getUser().getId());
        user.setName(dto.getUser().getName());
        user.setEmail(dto.getUser().getEmail());
        event.setUser(user);

        return event;
    }


    public EventOutputDTO toOutputDTO(CalendarModel model) {
        EventOutputDTO dto = new EventOutputDTO();
        dto.setId(model.getId());
        dto.setTitle(model.getTitle());
        dto.setLocation(model.getLocation());
        dto.setTime(model.getTime());
        dto.setOnline(model.isOnline());
        dto.setMaxParticipants(model.getMaxParticipants());
        return dto;
    }
}

