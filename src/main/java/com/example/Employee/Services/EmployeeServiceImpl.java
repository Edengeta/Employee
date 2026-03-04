package com.example.Employee.Services;

import com.example.Employee.entity.Employe;
import com.example.Employee.Repository.EmployeeRepository;
import com.example.Employee.ValidationDTO.EmployeeRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements  EmployeeService {
    private EmployeeRepository employeeRepository;
    private Employe Employee;

    public EmployeeServiceImpl(EmployeeRepository theEmployeeRepository) {
        employeeRepository = theEmployeeRepository;
    }

    @Autowired
    public List<Employe> findAll() {
        return employeeRepository.findAll();
    }

   // @Override
//    public Employee findById(Long theId) {
//        Optional<Employee> result = employeeRepository.findById(theId);
//        Employee theEmployee = null;
//        if(result.isPresent())
//        {
//            theEmployee =result.get();
//        }
//        else
//        {
//            //throw  new RuntimeException(" did not finf the employee");
//            return ResponseEntity.ok("Employee is not registered");
//        }
//        return theEmployee;
//    }
   @Override
    public Optional<Employe> findById(Long theId) {
        return employeeRepository.findById(theId);
    }

@Transactional
    @Override
    public Employe save(EmployeeRequest employeeRequest) {
       // Employee theEmployee = convertToEmployee(0, employeeRequest);
    Employe theEmployee = convertToEmployee(Long.valueOf(0), employeeRequest);
        return employeeRepository.save(theEmployee);
    }


    @Transactional
    @Override
    public void deleteByID(Long theId) {
        employeeRepository.deleteById(theId);
    }
    @Override
    public Employe convertToEmployee(Long id, EmployeeRequest employeeRequest)
    {
        return new Employe(id, employeeRequest.getFirstname(), employeeRequest.getLastname(), employeeRequest.getEmail());
    }
    @Transactional
    @Override
    public Employe update(Long id, EmployeeRequest employeeRequest) {
        Employe theemployee = convertToEmployee(id, employeeRequest);
        return employeeRepository.save(theemployee);
    }

}

