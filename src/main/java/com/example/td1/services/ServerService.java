package com.example.td1.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.td1.repositories.ServerRepository;
import com.example.td1.models.ServerModel;

import java.util.List;

@Service
public class ServerService {
    @Autowired
    private ServerRepository repo;

    public ServerModel createServer(String name) {
        if (repo.findByName(name).isPresent()) {
            throw new IllegalArgumentException("Un serveur deja existe");
        }
        ServerModel s = new ServerModel();
        s.setName(name);
        s.setStatus(false);
        return repo.save(s);
    }

    public List<ServerModel> listServers() {
        return repo.findAll();
    }

    public ServerModel renameServer(Long id, String newName) {
        ServerModel s = repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Server not found"));
        if (repo.findByName(newName).isPresent()) {
            throw new IllegalArgumentException("Nom deja utilise");
        }
        s.setName(newName);
        return repo.save(s);
    }

    public ServerModel getServerStatus(Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Server not found"));
    }

    public ServerModel startServer(Long id) {
        ServerModel s = repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Server not found"));
        s.setStatus(true);
        return repo.save(s);
    }

    public ServerModel stopServer(Long id) {
        ServerModel s = repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Server not found"));
        s.setStatus(false);
        return repo.save(s);
    }

    public void deleteServer(Long id) {
        ServerModel s = repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Server not found"));
        if (s.isStatus()) {
            throw new IllegalArgumentException("Impossible de supprimer un serveur en cours");
        }
        repo.deleteById(id);
    }
}
