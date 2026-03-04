package com.example.Employee.Controller;

import com.example.Employee.entity.Employe;
import com.example.Employee.Services.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
@Tag(name="employee rest api endpint ", description = "operation related to employee")
public class EmployeeRestController {
    //private static final Object Httpstatus = ok;
    // private EmployeeDAO employeeDAO;
    private EmployeeService employeeService;

    @Autowired
    public EmployeeRestController(EmployeeService theEmployeeService) {
        employeeService = theEmployeeService;
    }

    @Operation(summary = "get all employee ", description = "retrive all employee")
    @GetMapping("/findall")
    public List<Employe> findAll() {
        return employeeService.findAll();
    }

    // @ResponseStatus(Httpstatus.ok)
    @Operation(summary = "get employee  by ID ", description = "retrive  employee by ID ")
   // @GetMapping("/getemploye/{employeeId}")
//    public Employee getEmployee(@PathVariable @Min(value = 1) Long employeeId)
//    {
//       Employee  theEmployee = employeeService.findById(employeeId);
//               return theEmployee ;
//    }
//}
    // @GetMapping("/find/{id}")
    @GetMapping("/getemploye/{employeeId}")
    public ResponseEntity<?> findById(@PathVariable Long employeeId) {

        Optional<Employe> result = employeeService.findById(employeeId);

        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        } else {
            return ResponseEntity.ok("Employee is not registered");
        }
    }
}