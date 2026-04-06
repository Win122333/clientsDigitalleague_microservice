package digitalleague.chulkov.api;

import digitalleague.chulkov.ClientService;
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
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Override
    public ResponseEntity<List<ClientResponseDto>> getAllClients() {
        return ResponseEntity.ok(clientService.getAllClients());
    }

    @Override
    public ResponseEntity<ClientResponseDto> getClientById(Long id) {
        return ResponseEntity.ok(clientService.getClientById(id));
    }

    @Override
    public ResponseEntity<ClientResponseDto> saveClient(CreateClientRequestDto createClientRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.saveClient(createClientRequestDto));
    }

    @Override
    public ResponseEntity<ClientResponseDto> updateClient(Long id, UpdateClientRequestDto updateClientRequestDto) {
        return ResponseEntity.ok(clientService.updateClient(id, updateClientRequestDto));
    }
}
