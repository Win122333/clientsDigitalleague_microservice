package digitalleague.chulkov.mapper;

import digitalleague.chulkov.dto.ClientResponseDto;
import digitalleague.chulkov.dto.CreateClientRequestDto;
import digitalleague.chulkov.dto.UpdateClientRequestDto;
import digitalleague.chulkov.entity.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientResponseDto entityToResponseDto(Client client);
    Client createRequestToEntity(CreateClientRequestDto dto);
    Client updateRequestToEntity(UpdateClientRequestDto dto);
}
