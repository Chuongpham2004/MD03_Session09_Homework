package org.example.md03_session09_homework.dtos.res;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class EmployeeResponseDTO {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private BigDecimal salary;
    private String departmentName;
}
