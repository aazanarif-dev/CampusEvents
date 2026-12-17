package mapper;

import dto.EventDto;
import model.Event;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface EventMapper {

    EventDto toDTO(Event event);
    Event toEntity(EventDto eventDto);
    List<EventDto> toDTO(List<Event> events);
}