package org.example.md03_session09_homework.dtos.req;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class EmployeeCreateDTO {

    @NotBlank(message = "Email khong duoc de trong")
    @Email(message = "Email khong hop le")
    private String email;

    @NotBlank(message = "So dien thoai khong duoc de trong")
    @Pattern(regexp = "^(?:03|05|07|08|09)\\d{8}$", message = "So dien thoai khong hop le")
    private String phone;

    @NotNull(message = "Luong khong duoc de trong")
    @Min(value = 5000000, message = "Luong phai lon hon hoac bang 5 trieu")
    private BigDecimal salary;

    @NotNull(message = "Department ID khong duoc de trong")
    private Long departmentId;
}
