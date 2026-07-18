package org.example.md03_session09_homework.repositories;

import org.example.md03_session09_homework.models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEmployeeRepository extends JpaRepository<Employee,Long> {
    boolean existsByEmail(String email);
}
