package com.devsu.hackerearth.backend.client.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.client.exception.ClientExistException;
import com.devsu.hackerearth.backend.client.exception.ClientNotFoundException;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class ClientServiceImpl implements ClientService {

	private final ClientRepository clientRepository;

	public ClientServiceImpl(ClientRepository clientRepository) {
		this.clientRepository = clientRepository;
	}

	@Override
	public List<ClientDto> getAll() {
		return clientRepository.findAll().stream()
				.map(this::transformToDto)
				.collect(Collectors.toList());
	}

	@Override
	public ClientDto getById(Long id) {
		Client returnClient = clientRepository.findById(id)
				.orElseThrow(() -> new ClientNotFoundException(
						String.format("Client not found with id: %s", id.toString())));
		return transformToDto(returnClient);
	}

	@Override
	public ClientDto create(ClientDto clientDto) {
		if (clientRepository.existsByDni(clientDto.getDni())) {
			throw new ClientExistException(String.format("Client with Dni %s already exist", clientDto.getDni()));
		}
		Client newClient = transformtoEntity(clientDto);
		Client savedClient = clientRepository.save(newClient);
		log.info("New client created {}", newClient.toString());
		return transformToDto(savedClient);
	}

	@Override
	public ClientDto update(ClientDto clientDto) {
		Client existClient = clientRepository.findById(clientDto.getId())
				.orElseThrow(() -> new ClientNotFoundException(
						String.format("Client not found with id: %s", clientDto.getId().toString())));

		existClient.setName(clientDto.getName());
		existClient.setDni(clientDto.getDni());
		existClient.setGender(clientDto.getGender());
		existClient.setAge(clientDto.getAge());
		existClient.setAddress(clientDto.getAddress());
		existClient.setPhone(clientDto.getPhone());
		existClient.setPassword(clientDto.getPassword());
		existClient.setIsActive(clientDto.getIsActive());

		Client updatedClient = clientRepository.save(existClient);
		return transformToDto(updatedClient);
	}

	@Override
	public ClientDto partialUpdate(Long id, PartialClientDto partialClientDto) {
		Client existClient = clientRepository.findById(id)
				.orElseThrow(() -> new ClientNotFoundException(
						String.format("Client not found with id: %s", id.toString())));

		existClient.setIsActive(partialClientDto.getIsActive());
		Client updateClient = clientRepository.save(existClient);

		return transformToDto(updateClient);
	}

	@Override
	public void deleteById(Long id) {
		if (!clientRepository.existsById(id)) {
			throw new ClientNotFoundException(
					String.format("Client not found with id: %s", id.toString()));
		}

		clientRepository.deleteById(id);
	}

	private ClientDto transformToDto(Client client) {
		return ClientDto.builder()
				.id(client.getId())
				.name(client.getName())
				.dni(client.getDni())
				.gender(client.getGender())
				.age(client.getAge())
				.address(client.getAddress())
				.phone(client.getPhone())
				.password(client.getPassword())
				.isActive(client.getIsActive())
				.build();
	}

	private Client transformtoEntity(ClientDto clientDto) {
		Client client = new Client();
		client.setName(clientDto.getName());
		client.setDni(clientDto.getDni());
		client.setGender(clientDto.getGender());
		client.setAge(clientDto.getAge());
		client.setAddress(clientDto.getAddress());
		client.setPhone(clientDto.getPhone());
		client.setPassword(clientDto.getPassword());
		client.setIsActive(clientDto.getIsActive());
		return client;
	}
}
