package edu.bbte.idde.snim2308.mapper;

import edu.bbte.idde.snim2308.dto.EventDTO;
import edu.bbte.idde.snim2308.model.CalendarModel;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    public CalendarModel toEntity(EventDTO dto) {
        CalendarModel model = new CalendarModel();
        model.setId(dto.getId());
        model.setTitle(dto.getTitle());
        model.setLocation(dto.getLocation());
        model.setTime(dto.getTime());
        model.setOnline(dto.getOnline());
        model.setMaxParticipants(dto.getMaxParticipants());
        return model;
    }

    public EventDTO toDTO(CalendarModel entity) {
        EventDTO dto = new EventDTO();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setLocation(entity.getLocation());
        dto.setTime(entity.getTime());
        dto.setOnline(entity.isOnline());
        dto.setMaxParticipants(entity.getMaxParticipants());
        return dto;
    }
}
