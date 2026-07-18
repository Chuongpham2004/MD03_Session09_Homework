package org.example.md03_session09_homework.dtos.req;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class DepartmentDTO {
    @NotBlank(message = "Department name is required")
    @Size(min = 5,max=50,message = "Department name must be between 5 and 50 characters")
    private String name;
    //ko bat buoc, toi da 100 ky tu
    @Size(max = 100, message = "Description must not exceed 100 characters")
    private String description;
}
