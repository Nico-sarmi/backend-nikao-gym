package com.mygym.controller;

import com.mygym.model.Client;
import com.mygym.service.ClientService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/clients")
public class ClientController {
    private final ClientService service;
    public ClientController(ClientService service){ this.service = service; }

    @GetMapping
    public List<Client> list(){ return service.listAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Client> get(@PathVariable Long id){
        return service.find(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Client> create(@RequestBody Client c){
        Client saved = service.create(c);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Client> update(@PathVariable Long id, @RequestBody Client c){
        return service.find(id).map(existing -> {
            existing.setName(c.getName());
            existing.setDocument(c.getDocument());
            existing.setPhone(c.getPhone());
            existing.setEmail(c.getEmail());
            existing.setAddress(c.getAddress());
            service.create(existing);
            return ResponseEntity.ok(existing);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
