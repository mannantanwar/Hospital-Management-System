package com.example.hospital_management_system.repository;

import com.example.hospital_management_system.entity.Role;
import com.example.hospital_management_system.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}