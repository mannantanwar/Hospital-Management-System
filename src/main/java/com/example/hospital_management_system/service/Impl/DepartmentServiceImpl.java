package com.example.hospital_management_system.service.Impl;
import com.example.hospital_management_system.entity.Department;
import com.example.hospital_management_system.exception.DuplicateResourceException;
import com.example.hospital_management_system.exception.ResourceNotFoundException;
import com.example.hospital_management_system.repository.DepartmentRepository;
import com.example.hospital_management_system.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;

    @Override
    public Department createDepartment(Department department) {
        departmentRepository.findByName(department.getName())
                .ifPresent(d -> {
                    throw new DuplicateResourceException("Department already exists with name: " + department.getName());
                });

        return departmentRepository.save(department);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }

    @Override
    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }

}
