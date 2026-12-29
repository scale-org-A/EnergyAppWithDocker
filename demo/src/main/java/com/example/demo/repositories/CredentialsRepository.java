package com.example.demo.repositories;

import com.example.demo.entities.Credential;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CredentialsRepository extends JpaRepository<Credential, Long> {
    Optional<Credential> findByUsername(String name);
    List<Credential> findAllByUsernameIn(List<String> usernames);
}
