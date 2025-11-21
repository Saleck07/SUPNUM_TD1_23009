package com.example.td1.controllers;

import com.example.td1.dto.CreateServerRequest;
import com.example.td1.dto.RenameServerRequest;
import com.example.td1.models.ServerModel;
import com.example.td1.services.ServerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
public class ServerControllers {
    
    @Autowired
    private ServerService serverService;

    @PostMapping
    public ResponseEntity<ServerModel> createServer(@RequestBody CreateServerRequest request) {
        ServerModel server = serverService.createServer(request.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(server);
    }

    @GetMapping
    public ResponseEntity<List<ServerModel>> listServers() {
        return ResponseEntity.ok(serverService.listServers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServerModel> getServerStatus(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.getServerStatus(id));
    }

    @PutMapping("/{id}/rename")
    public ResponseEntity<ServerModel> renameServer(@PathVariable Long id, @RequestBody RenameServerRequest request) {
        return ResponseEntity.ok(serverService.renameServer(id, request.getNewName()));
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<ServerModel> startServer(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.startServer(id));
    }

    @PostMapping("/{id}/stop")
    public ResponseEntity<ServerModel> stopServer(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.stopServer(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServer(@PathVariable Long id) {
        serverService.deleteServer(id);
        return ResponseEntity.noContent().build();
    }
}
