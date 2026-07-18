package org.example.md03_session09_homework.services;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.example.md03_session09_homework.dtos.req.EmployeeCreateDTO;
import org.example.md03_session09_homework.dtos.res.EmployeeResponseDTO;
import org.example.md03_session09_homework.exceptions.DuplicateResourceException;
import org.example.md03_session09_homework.exceptions.InvalidFileException;
import org.example.md03_session09_homework.exceptions.ResourceNotFoundException;
import org.example.md03_session09_homework.models.Department;
import org.example.md03_session09_homework.models.Employee;
import org.example.md03_session09_homework.repositories.IDepartmentRepository;
import org.example.md03_session09_homework.repositories.IEmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final IEmployeeRepository employeeRepository;
    private final IDepartmentRepository departmentRepository;
    private final Cloudinary cloudinary;
    private static final long MAX_FILE_SIZE = 2 * 1024 * 1024;

    public Employee createEmployee(EmployeeCreateDTO dto) {
        Department department = departmentRepository.findById(dto.getDepartmentId()).orElseThrow(() -> new ResourceNotFoundException("Phòng ban không tồn tại"));
        if (employeeRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email đã được sử dụng");
        }
        Employee employee = Employee.builder()
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .salary(dto.getSalary())
                .department(department)
                .build();
        return employeeRepository.save(employee);
    }

    public List<EmployeeResponseDTO> findAll() {
        List<Employee> employees = employeeRepository.findAll();

        return employees.stream()
                .map(employee -> {
                            EmployeeResponseDTO dto = new EmployeeResponseDTO();
                            dto.setId(employee.getId());
                            dto.setFullName(employee.getFullName());
                            dto.setEmail(employee.getEmail());
                            dto.setPhone(employee.getPhone());
                            dto.setSalary(employee.getSalary());
                            dto.setDepartmentName(employee.getDepartment().getName());
                            return dto;
                        }
                ).toList();

    }

    public EmployeeResponseDTO updateAvatar(Long employeeId, MultipartFile file) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Nhân viên không tồn tại"));
        if (file == null || file.isEmpty()) {
            throw new InvalidFileException("Vui lòng đính kèm file ảnh");
        }
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new InvalidFileException("File ảnh quá lớn, vui lòng chọn file có kích thước nhỏ hơn 2MB");
        }

        String originalFileName = file.getOriginalFilename();
        if (originalFileName == null) {
            throw new InvalidFileException("Ten file khong hop le");
        }

        String lowerCaseName = originalFileName.toLowerCase();
        if (!(lowerCaseName.endsWith(".jpg") || lowerCaseName.endsWith(".jpeg") || lowerCaseName.endsWith(".png"))) {
            throw new InvalidFileException("File ảnh không hợp lệ, vui lòng chọn file có định dạng .jpg, .jpeg hoặc .png");
        }
        String avatarUrl = "";
        try {
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap("folder", "employees_avatar"));
            avatarUrl = uploadResult.get("secure_url").toString();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi kết nối với Cloudinary khi upload ảnh.", e);
        }
        employee.setAvatarUrl(avatarUrl);
        Employee updatedEmployee = employeeRepository.save(employee);
        return mapToResponseDTO(updatedEmployee);
    }

    private EmployeeResponseDTO mapToResponseDTO(Employee employee) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(employee.getId());
        dto.setFullName(employee.getFullName());
        dto.setEmail(employee.getEmail());
        dto.setPhone(employee.getPhone());
        dto.setSalary(employee.getSalary());
        dto.setDepartmentName(employee.getDepartment().getName());
        return dto;
    }
}
