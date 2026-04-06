package digitalleague.chulkov.service;

import digitalleague.chulkov.dto.ClientResponseDto;
import digitalleague.chulkov.dto.CreateClientRequestDto;
import digitalleague.chulkov.dto.UpdateClientRequestDto;
import digitalleague.chulkov.entity.Client;
import digitalleague.chulkov.entity.enums.Status;
import digitalleague.chulkov.exception.ClientNotFoundException;
import digitalleague.chulkov.mapper.ClientMapper;
import digitalleague.chulkov.repository.ClientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Transactional
    public void deleteClient(Long id) {
        Client clientForDelete = clientRepository.findById(id).orElseThrow(
                () -> new ClientNotFoundException("клиент с id == " + id + " не найден"));
        log.debug("Удаление клиента с id == {}", id);
        clientRepository.delete(clientForDelete);
    }

    public List<ClientResponseDto> getAllClients() {
        log.debug("Вызван getAllClients");
        return clientRepository.findAll().stream()
                .map(clientMapper::entityToResponseDto).toList();
    }

    public ClientResponseDto getClientById(Long id) {
        log.debug("Вызван getClientById с id == {}", id);
        return clientMapper.entityToResponseDto(clientRepository.findById(id).orElseThrow(
                () -> new ClientNotFoundException("клиент с id == " + id + " не найден")));
    }

    @Transactional
    public ClientResponseDto saveClient(CreateClientRequestDto dto) {
        Client clientToSave = clientMapper.createRequestToEntity(dto);
        OffsetDateTime currTime = OffsetDateTime.now();
        clientToSave.setStatus(Status.ACTIVE);
        clientToSave.setCreateDttm(currTime);
        clientToSave.setModifyDttm(currTime);
        log.debug("Сохранен клиент с временем {}", currTime);
        return clientMapper.entityToResponseDto(clientRepository.save(clientToSave));
    }

    @Transactional
    public ClientResponseDto updateClient(Long id, UpdateClientRequestDto dto) {
        Client clientForUpdate = clientRepository.findById(id).orElseThrow(
                () -> new ClientNotFoundException("клиент с id == " + id + " не найден"));
        clientForUpdate.setModifyDttm(OffsetDateTime.now());
        clientForUpdate.setFullName(dto.getFullName());
        clientForUpdate.setStatus(dto.getStatus());
        return clientMapper.entityToResponseDto(clientRepository.save(clientForUpdate));
    }
}
