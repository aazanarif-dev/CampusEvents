package dto;

import model.RegistrationStatus;
import java.time.LocalDate;

public record RegistrationDto(

        Long id,
        LocalDate registrationDate,
        RegistrationStatus status,
        Long eventId,
        Long participantId
) {
}