package com.devsu.hackerearth.backend.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.devsu.hackerearth.backend.client.controller.ClientController;
import com.devsu.hackerearth.backend.client.exception.ClientNotFoundException;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;
import com.devsu.hackerearth.backend.client.service.ClientService;
import com.devsu.hackerearth.backend.client.service.ClientServiceImpl;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class sampleTest {

    @Autowired
    private TestRestTemplate restTemplate;

    private ClientService clientService = mock(ClientService.class);
    private ClientRepository clientRepository = mock(ClientRepository.class);
    private ClientController clientController = new ClientController(clientService);

    @Test
    void createClientTest() {
        // Arrange
        ClientDto newClient = new ClientDto(1L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999", true);
        ClientDto createdClient = new ClientDto(1L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999",
                true);
        when(clientService.create(newClient)).thenReturn(createdClient);

        // Act
        ResponseEntity<ClientDto> response = clientController.create(newClient);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(createdClient, response.getBody());
    }

    @Test
    void getClientByIdSuccess() {

        ClientService realClientService = new ClientServiceImpl(clientRepository);
        Long clientId = 1L;
        Client client = createClient();
        client.setId(clientId);

        when(clientRepository.findById(clientId)).thenReturn(Optional.of(client));

        ClientDto result = realClientService.getById(clientId);

        assertNotNull(result);
        assertEquals(clientId, result.getId());
    }

    @Test
    void partialUpdateClientSuccess() {

        ClientService realClientService = new ClientServiceImpl(clientRepository);
        Long clientId = 1L;
        Client existingClient = createClient();
        existingClient.setId(clientId);
        existingClient.setIsActive(true);

        PartialClientDto partialClientDto = PartialClientDto.builder().isActive(false).build();

        when(clientRepository.findById(clientId)).thenReturn(Optional.of(existingClient));
        when(clientRepository.save(any(Client.class))).thenReturn(existingClient);

        ClientDto result = realClientService.partialUpdate(clientId, partialClientDto);

        assertNotNull(result);
        assertFalse(result.getIsActive());
        verify(clientRepository).save(existingClient);

    }

    @Test
    void partialUpdateClientNotFound() {

        ClientService realClientService = new ClientServiceImpl(clientRepository);
        Long clientId = 2644L;

        PartialClientDto partialClientDto = PartialClientDto.builder().isActive(false).build();

        when(clientRepository.findById(clientId)).thenReturn(Optional.empty());

        assertThrows(ClientNotFoundException.class, () -> realClientService.partialUpdate(clientId, partialClientDto));

    }

    // INTEGRATION TEST

    @Test
    @SuppressWarnings("null")
    void testCreateClientIntegration() {
        ClientDto newClient = new ClientDto(10L, "Dni", "Name", "Password",
                "Gender", 1, "Address", "9999999999", true);

        ResponseEntity<ClientDto> response = restTemplate.postForEntity("/api/clients", newClient, ClientDto.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody().getId());

    }

    private Client createClient() {
        Client client = new Client();
        client.setName("Name test");
        client.setDni("1726098765");
        client.setGender("Men");
        client.setAge(99);
        client.setAddress("Address test");
        client.setPhone("0987654321");
        client.setPassword("passwordtest");
        client.setIsActive(true);
        return client;
    }
}
