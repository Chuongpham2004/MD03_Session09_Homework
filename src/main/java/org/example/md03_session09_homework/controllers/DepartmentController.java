package org.example.md03_session09_homework.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.md03_session09_homework.dtos.req.DepartmentDTO;
import org.example.md03_session09_homework.models.Department;
import org.example.md03_session09_homework.services.DepartmentService;
import org.example.md03_session09_homework.wrapper.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Department>> createDepartment(@Valid @RequestBody DepartmentDTO dto) {
        Department newDepartment = departmentService.createDepartment(dto);
        ApiResponse<Department> response = new ApiResponse<>(
                "SUCCESS",
                "Thêm mới phòng ban thành công",
                newDepartment
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


}
