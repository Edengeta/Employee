package com.example.Employee.Repository;

import com.example.Employee.entity.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employe, Long> {
}
