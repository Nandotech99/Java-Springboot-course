package com.example.desafio_cap_03.Service;

import com.example.desafio_cap_03.DTO.ClientDTO;
import com.example.desafio_cap_03.Entities.Client;
import com.example.desafio_cap_03.Repository.ClientRepository;
import com.example.desafio_cap_03.Service.Exception.DatabaseException;
import com.example.desafio_cap_03.Service.Exception.NotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.dao.DataIntegrityViolationException;
import jakarta.persistence.EntityNotFoundException;


@Service
public class ClientService {

    @Autowired
    private ClientRepository repository;

    @Transactional(readOnly = true)
    public ClientDTO findByID(Long id) {

        Client client = repository.findById(id).orElseThrow(() -> new NotFound("Cliente não encontrado"));

        ClientDTO dto = new ClientDTO(client);

        return dto;
    }

    @Transactional(readOnly = true)
    public Page<ClientDTO> findAll(Pageable pageable) {

        Page<Client> result = repository.findAll(pageable);

        return result.map(x -> new ClientDTO(x.getId(),
                x.getName(),
                x.getCpf(),
                x.getIncome(),
                x.getBirthDate(),
                x.getChildren()));
    }

    @Transactional
    public ClientDTO insert(ClientDTO dto) {

        Client client = new Client();
        client.setId(dto.getId());
        client.setName(dto.getName());
        client.setCpf(dto.getCpf());
        client.setIncome(dto.getIncome());
        client.setBirthDate(dto.getBirthDate());
        client.setChildren(dto.getChildren());

        repository.save(client);

        return new ClientDTO(client);
    }

    @Transactional
    public ClientDTO update(Long id, ClientDTO dto) {
try {
    Client client = repository.getReferenceById(id);

    client.setId(dto.getId());
    client.setName(dto.getName());
    client.setCpf(dto.getCpf());
    client.setIncome(dto.getIncome());
    client.setBirthDate(dto.getBirthDate());
    client.setChildren(dto.getChildren());

    repository.save(client);

    return new ClientDTO(client);
}catch (EntityNotFoundException e){
    throw new NotFound("Cliente não encontrado");
}
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) throws DatabaseException {
        if (!repository.existsById(id)) {
            throw new DatabaseException("Cliente não encontrado");
        }
        try {
            repository.deleteById(id);
        }
  catch(DataIntegrityViolationException e){
                throw new DatabaseException("Falha de integridade referencial");
            }


    }

}
