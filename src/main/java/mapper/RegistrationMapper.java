package mapper;

import dto.RegistrationDto;
import model.Registration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface RegistrationMapper {

    @Mapping(source = "event.id", target = "eventId")
    @Mapping(source = "participant.id", target = "participantId")
    RegistrationDto toDTO(Registration registration);

    @Mapping(target = "event", ignore = true)
    @Mapping(target = "participant", ignore = true)
    Registration toEntity(RegistrationDto registrationDto);

    List<RegistrationDto> toDTO(List<Registration> registrations);
}