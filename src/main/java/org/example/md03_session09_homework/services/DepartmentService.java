package org.example.md03_session09_homework.services;

import lombok.RequiredArgsConstructor;
import org.example.md03_session09_homework.dtos.req.DepartmentDTO;
import org.example.md03_session09_homework.models.Department;
import org.example.md03_session09_homework.repositories.IDepartmentRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final IDepartmentRepository departmentRepository;

    public Department createDepartment(DepartmentDTO dto) {
        Department department = Department.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
        return departmentRepository.save(department);
    }
}
