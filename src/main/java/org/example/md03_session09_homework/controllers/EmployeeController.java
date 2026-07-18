package org.example.md03_session09_homework.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.md03_session09_homework.dtos.req.EmployeeCreateDTO;
import org.example.md03_session09_homework.dtos.res.EmployeeResponseDTO;
import org.example.md03_session09_homework.models.Employee;
import org.example.md03_session09_homework.services.EmployeeService;
import org.example.md03_session09_homework.wrapper.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(@Valid @RequestBody EmployeeCreateDTO dto) {
        Employee newEmployee = employeeService.createEmployee(dto);
        ApiResponse<Employee> response = new ApiResponse<>(
                "SUCCESS",
                "Them moi nhan vien thanh cong",
                newEmployee
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponseDTO>>> findAllEmployees() {
        List<EmployeeResponseDTO> employees = employeeService.findAll();
        ApiResponse<List<EmployeeResponseDTO>> response = new ApiResponse<>(
                "SUCCESS",
                "Lay danh sach nhan vien thanh cong",
                employees
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{id}/avatar")
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> uploadAvatar(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        EmployeeResponseDTO updatedEmployee = employeeService.updateAvatar(id, file);
        ApiResponse<EmployeeResponseDTO> response = new ApiResponse<>(
                "SUCCESS",
                "Cap nhat avatar thanh cong",
                updatedEmployee
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
