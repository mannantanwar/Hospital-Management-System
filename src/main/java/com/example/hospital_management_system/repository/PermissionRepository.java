package com.example.hospital_management_system.repository;

import com.example.hospital_management_system.entity.Permission;
import com.example.hospital_management_system.entity.PermissionName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PermissionRepository extends JpaRepository<Permission, Long> {
    Optional<Permission> findByName(PermissionName Name);
}