package com.example.Employee.Services;

import com.example.Employee.ValidationDTO.EmployeeRequest;
import com.example.Employee.entity.Employe;
//import com.example.Employee.ValidationDTO.EmployeeRequest;

import java.util.List;
import java.util.Optional;



public interface EmployeeService {

    public List<Employe> findAll();

//Employee findById(Long theId);
Optional<Employe> findById(Long theId);
Employe save(EmployeeRequest employeeRequest);
void deleteByID (Long theId);
  Employe convertToEmployee(Long theId, EmployeeRequest employeeRequest );

    Employe update(Long id, EmployeeRequest employeeRequest);
}
