package mapper;

import dto.ParticipantDto;
import model.Participant;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ParticipantMapper {

    ParticipantDto toDTO(Participant participant);
    Participant toEntity(ParticipantDto participantDto);
    List<ParticipantDto> toDTO(List<Participant> participants);
}