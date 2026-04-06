package digitalleague.chulkov.service;

import digitalleague.chulkov.dto.ClientResponseDto;
import digitalleague.chulkov.entity.Client;
import digitalleague.chulkov.exception.ClientNotFoundException;
import digitalleague.chulkov.mapper.ClientMapper;
import digitalleague.chulkov.repository.ClientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientServiceTest {
    @Mock
    private ClientRepository clientRepository;
    @Mock
    private ClientMapper clientMapper;
    @InjectMocks
    private ClientService clientService;

    private Client testClient;
    private ClientResponseDto testResponseDto;

    @BeforeEach
    void setUp() {
        testClient = new Client();
        testClient.setId(1L);
        testClient.setFullName("Иванов Иван Иванович");

        testResponseDto = new ClientResponseDto();
        testResponseDto.setId(1L);
        testResponseDto.setFullName("Иванов Иван Иванович");
    }

    @Test
    void deleteClient_Success_CallsRepositoryDelete() {
        when(clientRepository.findById(1L)).thenReturn(Optional.of(testClient));
        clientService.deleteClient(1L);
        verify(clientRepository, times(1)).delete(testClient);
    }

    @Test
    void deleteClient_NotFound_ThrowsException() {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ClientNotFoundException.class, () -> clientService.deleteClient(99L));
        verify(clientRepository, Mockito.never()).delete(any());
    }

    @Test
    void getClientById_Success_ReturnsClient() {
        when(clientRepository.findById(1L)).thenReturn(Optional.of(testClient));
        when(clientMapper.entityToResponseDto(testClient)).thenReturn(testResponseDto);
        ClientResponseDto result = clientService.getClientById(1L);
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        verify(clientRepository, times(1)).findById(1L);
    }
}