package com.example.td1.repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.td1.models.ServerModel;
public interface ServerRepository extends JpaRepository<ServerModel, Long> {
    java.util.Optional<ServerModel> findByName(String name);
}
