package digitalleague.chulkov.api;

import digitalleague.chulkov.entity.Client;
import digitalleague.chulkov.entity.enums.Gender;
import digitalleague.chulkov.entity.enums.Status;
import digitalleague.chulkov.repository.ClientRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Transactional
@SpringBootTest
@AutoConfigureMockMvc
public class ClientDelegateIT {
    @Autowired
    MockMvc mockMvc;
    @Autowired
    ClientRepository clientRepository;

    private static final String BASE_URL = "/api/clients";

    @Test
    @DisplayName("POST: Создается и сохраняется в бд клиент со статусом ACTIVE по умолчанию")
    void saveClient_RequestIsValid_ReturnsCreatedAndSavesToDb() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "gender": "М",
                                  "fullName": "Иванов Иван Иванович"
                                }
                                """)
                )
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.fullName").value("Иванов Иван Иванович"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.gender").value("М"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("ACTIVE"));

        var clients = clientRepository.findAll();
        assertEquals(11, clients.size());

        var savedClient = clients.get(clients.size() - 1);
        assertEquals("Иванов Иван Иванович", savedClient.getFullName());
        assertEquals(Gender.М, savedClient.getGender());
        assertEquals(Status.ACTIVE, savedClient.getStatus());
    }

    @Test
    @DisplayName("GET: Возвращается список всех клиентов")
    void getAllClients_ReturnsListOfClients() throws Exception {
        Client client1 = createTestClient("Первый Клиент", Gender.М);
        Client client2 = createTestClient("Вторая Клиентка", Gender.Ж);
        clientRepository.save(client1);
        clientRepository.save(client2);

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_URL))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.length()").value(12))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].fullName").value("Иванов Иван Иванович"));
    }

    @Test
    @DisplayName("GET /{id}: Успешное получение существующего клиента по ID")
    void getClientById_ClientExists_ReturnsClient() throws Exception {
        Client client = createTestClient("Поисковый Клиент", Gender.М);
        client = clientRepository.save(client);

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_URL + "/{id}", client.getId()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(client.getId()))
                .andExpect(MockMvcResultMatchers.jsonPath("$.fullName").value("Поисковый Клиент"));
    }

    @Test
    @DisplayName("GET /{id}: Возвращается 404, если клиента не существует")
    void getClientById_ClientNotFound_Returns404() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get(BASE_URL + "/99999"))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("PUT /{id}: Обновляется информация о клиенте в БД")
    void updateClient_RequestIsValid_UpdatesClientAndReturnsOk() throws Exception {
        Client client = createTestClient("Старое Имя", Gender.М);
        client = clientRepository.save(client);

        mockMvc.perform(MockMvcRequestBuilders.put(BASE_URL + "/{id}", client.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "fullName": "Новое Имя",
                                  "status": "INACTIVE"
                                }
                                """)
                )
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.fullName").value("Новое Имя"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("INACTIVE"));

        Client updatedClient = clientRepository.findById(client.getId()).orElseThrow();
        assertEquals("Новое Имя", updatedClient.getFullName());
        assertEquals(Status.INACTIVE, updatedClient.getStatus());
    }

    @Test
    @DisplayName("DELETE /{id}: Физическое удаление клиента из БД")
    void deleteClient_ClientExists_DeletesClientAndReturns204() throws Exception {
        Client client = createTestClient("Клиент Под Удаление", Gender.М);
        client = clientRepository.save(client);

        mockMvc.perform(MockMvcRequestBuilders.delete(BASE_URL + "/{id}", client.getId()))
                .andExpect(MockMvcResultMatchers.status().isNoContent());

        assertTrue(clientRepository.findById(client.getId()).isEmpty());
    }

    private Client createTestClient(String fullName, Gender gender) {
        Client client = new Client();
        client.setFullName(fullName);
        client.setGender(gender);
        client.setStatus(Status.ACTIVE);
        client.setCreateDttm(OffsetDateTime.now());
        client.setModifyDttm(OffsetDateTime.now());
        return client;
    }
}