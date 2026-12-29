package com.example.demo.repositories;

import com.example.demo.entities.Role;
import com.example.demo.enums.RoleName;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Transactional
public interface RoleRepository  extends JpaRepository<Role, Long> {
    Optional<Role> findRoleByName(RoleName name);
}
