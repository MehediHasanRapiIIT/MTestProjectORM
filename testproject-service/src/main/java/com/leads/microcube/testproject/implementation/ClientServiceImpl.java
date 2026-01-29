package com.leads.microcube.testproject.implementation;

import com.leads.microcube.testproject.command.*;
import com.leads.microcube.testproject.contract.ClientService;
import com.leads.microcube.testproject.entity.AccountDetails;
import com.leads.microcube.testproject.entity.AddressDetails;
import com.leads.microcube.testproject.entity.Client;
import com.leads.microcube.testproject.entity.ClientDetails;
import com.leads.microcube.testproject.mapper.AccountMapper;
import com.leads.microcube.testproject.mapper.AddressMapper;
import com.leads.microcube.testproject.mapper.ClientDetailsMapper;
import com.leads.microcube.testproject.mapper.ClientMapper;
import com.leads.microcube.testproject.query.GetClientResponse;
import com.leads.microcube.testproject.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientServiceImpl implements ClientService {

  private final ClientRepository clientRepository;
  private final ClientMapper clientMapper;
  private final ClientDetailsMapper clientDetailsMapper;
  private final AddressMapper addressMapper;
  private final AccountMapper accountMapper;

  public ClientServiceImpl(
      ClientRepository clientRepository,
      ClientMapper clientMapper,
      ClientDetailsMapper clientDetailsMapper,
      AddressMapper addressMapper,
      AccountMapper accountMapper) {
    this.clientRepository = clientRepository;
    this.clientMapper = clientMapper;
    this.clientDetailsMapper = clientDetailsMapper;
    this.addressMapper = addressMapper;
    this.accountMapper = accountMapper;
  }

  @Override
  @Transactional
  public CreateClientResponse createClient(CreateClientRequest request) {
    // Create client master record
    Client client = new Client();
    client.setClientName(request.getClientName());
    client.setRecordUserId("SYSTEM");

    // Link client details if provided
    if (request.getClientDetails() != null) {
      ClientDetails details = clientDetailsMapper.toEntity(request.getClientDetails(), null);
      details.setClient(client);
      client.setClientDetails(details);
    }

    // Link addresses if provided
    if (request.getAddresses() != null && !request.getAddresses().isEmpty()) {
      for (AddressCommand addressCmd : request.getAddresses()) {
        AddressDetails address = addressMapper.toEntity(addressCmd, null);
        address.setClient(client);
        address.setClientId(null); // Will be set by setClient or cascade if using standard mapping
        client.getAddresses().add(address);
      }
    }

    // Link accounts if provided
    if (request.getAccounts() != null && !request.getAccounts().isEmpty()) {
      for (AccountCommand accountCmd : request.getAccounts()) {
        AccountDetails account = accountMapper.toEntity(accountCmd, null);
        account.setClient(client);
        client.getAccounts().add(account);
      }
    }

    client = clientRepository.save(client);
    Long clientId = client.getClientId();

    return new CreateClientResponse(clientId, "Client created successfully with ID: " + clientId, "SUCCESS");
  }

  @Override
  public GetClientResponse getClientById(Long clientId) {
    Client client = clientRepository.findById(clientId).orElse(null);
    if (client == null)
      return null;

    GetClientResponse response = clientMapper.toResponse(client);

    // Fetch details
    if (client.getClientDetails() != null) {
      response.setClientDetails(clientDetailsMapper.toQuery(client.getClientDetails()));
    }

    // Fetch addresses
    response.setAddresses(client.getAddresses().stream()
        .map(addressMapper::toQuery)
        .collect(Collectors.toList()));

    // Fetch accounts
    response.setAccounts(client.getAccounts().stream()
        .map(accountMapper::toQuery)
        .collect(Collectors.toList()));

    return response;
  }

  @Override
  public List<GetClientResponse> getAllClients() {
    return clientRepository.findAll().stream()
        .map(clientMapper::toResponse)
        .collect(Collectors.toList());
  }

  @Override
  @Transactional
  public CreateClientResponse updateClient(Long clientId, CreateClientRequest request) {
    Client client = clientRepository.findById(clientId).orElseThrow(() -> new RuntimeException("Client not found"));
    client.setClientName(request.getClientName());
    client.setRecordUserId("SYSTEM");

    // Update details
    if (request.getClientDetails() != null) {
      ClientDetails details = client.getClientDetails();
      if (details == null) {
        details = new ClientDetails();
        details.setClient(client);
        client.setClientDetails(details);
      }
      details.setFatherName(request.getClientDetails().getFatherName());
      details.setMotherName(request.getClientDetails().getMotherName());
      details.setGender(request.getClientDetails().getGender());
      details.setDateOfBirth(request.getClientDetails().getDateOfBirth());
      details.setMaritalStatus(request.getClientDetails().getMaritalStatus());
      details.setSpouseName(request.getClientDetails().getSpouseName());
      details.setNid(request.getClientDetails().getNid());
      details.setRecordUserId("SYSTEM");
    }

    // Note: Addresses and accounts updates would go here too if needed.
    // clientRepository.save(client); // Optional in @Transactional, but keeps it
    // explicit

    return new CreateClientResponse(
        clientId,
        "Client updated successfully",
        "SUCCESS");
  }

  @Override
  @Transactional
  public void deleteClient(Long clientId) {
    clientRepository.deleteById(clientId);
  }
}
