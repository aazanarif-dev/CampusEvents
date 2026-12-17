package dto;

import model.EventStatus;
import java.time.LocalDateTime;

public record EventDto(

        Long id,
        String title,
        String description,
        String location,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime,
        EventStatus status
) {
}