package com.example.hospital_management_system.Config;

import com.example.hospital_management_system.entity.*;
import com.example.hospital_management_system.repository.PermissionRepository;
import com.example.hospital_management_system.repository.RoleRepository;
import com.example.hospital_management_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        seedPermissions();
        seedRoles();
        seedAdminUser();
    }

    private void seedPermissions() {
        Arrays.stream(PermissionName.values()).forEach(permissionName -> {
            permissionRepository.findByName(permissionName)
                    .orElseGet(() -> {
                        Permission permission = new Permission();
                        permission.setName(permissionName);
                        return permissionRepository.save(permission);
                    });
        });
    }

    private void seedRoles() {
        Role adminRole = roleRepository.findByName(RoleName.ADMIN)
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName(RoleName.ADMIN);
                    return roleRepository.save(role);
                });

        Role doctorRole = roleRepository.findByName(RoleName.DOCTOR)
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName(RoleName.DOCTOR);
                    return roleRepository.save(role);
                });

        Role receptionistRole = roleRepository.findByName(RoleName.RECEPTIONIST)
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName(RoleName.RECEPTIONIST);
                    return roleRepository.save(role);
                });

        Role patientRole = roleRepository.findByName(RoleName.PATIENT)
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName(RoleName.PATIENT);
                    return roleRepository.save(role);
                });

        Set<Permission> allPermissions = new HashSet<>(permissionRepository.findAll());
        adminRole.setPermissions(allPermissions);
        roleRepository.save(adminRole);

        doctorRole.setPermissions(getPermissions(
                PermissionName.DOCTOR_READ,
                PermissionName.PATIENT_READ,
                PermissionName.APPOINTMENT_READ,
                PermissionName.APPOINTMENT_UPDATE
        ));
        roleRepository.save(doctorRole);

        receptionistRole.setPermissions(getPermissions(
                PermissionName.PATIENT_CREATE,
                PermissionName.PATIENT_READ,
                PermissionName.APPOINTMENT_CREATE,
                PermissionName.APPOINTMENT_READ
        ));
        roleRepository.save(receptionistRole);

        patientRole.setPermissions(getPermissions(
                PermissionName.PATIENT_READ,
                PermissionName.APPOINTMENT_READ
        ));
        roleRepository.save(patientRole);
    }

    private Set<Permission> getPermissions(PermissionName... permissionNames) {
        Set<Permission> permissions = new HashSet<>();

        Arrays.stream(permissionNames).forEach(permissionName -> {
            Permission permission = permissionRepository.findByName(permissionName)
                    .orElseThrow(() -> new RuntimeException("Permission not found: " + permissionName));
            permissions.add(permission);
        });

        return permissions;
    }

    private void seedAdminUser() {
        userRepository.findByEmail("admin@hms.com")
                .orElseGet(() -> {
                    Role adminRole = roleRepository.findByName(RoleName.ADMIN)
                            .orElseThrow(() -> new RuntimeException("Admin role not found"));

                    User admin = new User();
                    admin.setFullName("Admin User");
                    admin.setEmail("admin@hms.com");
                    admin.setPassword(passwordEncoder.encode("admin123"));
                    admin.setEnabled(true);
                    admin.setRoles(Set.of(adminRole));

                    return userRepository.save(admin);
                });
    }
}
