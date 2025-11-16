package com.mygym.service;

import com.mygym.model.Client;
import com.mygym.repository.ClientRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    private final ClientRepository repo;
    public ClientService(ClientRepository repo){ this.repo = repo; }

    public Client create(Client c){ return repo.save(c); }
    public Optional<Client> find(Long id){ return repo.findById(id); }
    public List<Client> listAll(){ return repo.findAll(); }
    public List<Client> search(String q){ return repo.findByNameContainingIgnoreCase(q); }
    public void delete(Long id){ repo.deleteById(id); }
}
