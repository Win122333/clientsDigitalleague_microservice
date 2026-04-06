package digitalleague.chulkov.api;

import digitalleague.chulkov.service.ClientService;
import digitalleague.chulkov.dto.ClientResponseDto;
import digitalleague.chulkov.dto.CreateClientRequestDto;
import digitalleague.chulkov.dto.UpdateClientRequestDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClientDelegateImpl implements ApiApiDelegate {
    private final ClientService clientService;

    @Override
    public ResponseEntity<Void> deleteClient(Long id) {
        log.info("called deleteClient client with id == {}", id);
        clientService.deleteClient(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Override
    public ResponseEntity<List<ClientResponseDto>> getAllClients() {
        log.info("called getAllClients");
        return ResponseEntity.ok(clientService.getAllClients());
    }

    @Override
    public ResponseEntity<ClientResponseDto> getClientById(Long id) {
        log.info("called getClientById client with id == {}", id);
        return ResponseEntity.ok(clientService.getClientById(id));
    }

    @Override
    public ResponseEntity<ClientResponseDto> saveClient(CreateClientRequestDto createClientRequestDto) {
        log.info("called saveClient == {}", createClientRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.saveClient(createClientRequestDto));
    }

    @Override
    public ResponseEntity<ClientResponseDto> updateClient(Long id, UpdateClientRequestDto updateClientRequestDto) {
        log.info("called updateClient == {} и id == {}", updateClientRequestDto, id);
        return ResponseEntity.ok(clientService.updateClient(id, updateClientRequestDto));
    }
}
