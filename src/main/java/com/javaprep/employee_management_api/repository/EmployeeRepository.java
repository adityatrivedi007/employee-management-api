package com.javaprep.employee_management_api.repository;

import com.javaprep.employee_management_api.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    public Employee findByEmail(String username);
    public boolean existsByEmail(String username);
}
