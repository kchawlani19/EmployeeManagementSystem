package com.employe_management.Employee_management_system.controller;


import com.employe_management.Employee_management_system.Model.Employee;
import com.employe_management.Employee_management_system.dto.EmployeeDTO;
import com.employe_management.Employee_management_system.service.EmployeeService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController  //combines @Controller + @RequestBody--> converts return values into json
@RequestMapping("/api/employees")  // root url for all employee apis
public class EmployeeController {

    private static final Logger logger = LogManager.getLogger(EmployeeController.class);


    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody EmployeeDTO dto){
        return ResponseEntity.ok(employeeService.createEmployee(dto));
    }
    //RequestBody-> converts incoming JSON-> java object(EmployeeDTO)
    //@Valid-> triggers validation rule inside EmployeeDTO
    //Client → Controller → Validates DTO → Calls service.createEmployee() → Returns saved Employee

    //@PathVariable->Binds {id} to method argument
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeDTO dto){
        return ResponseEntity.ok(employeeService.updateEmployee(id,dto));
    }

    @GetMapping("/get")
    public ResponseEntity<List<Employee>> getAll(){
        return ResponseEntity.ok(employeeService.getAllEmployees());

    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @GetMapping("/search")
    public List<Employee> searchEmployees(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String designation,
            @RequestParam(required = false) Double minSalary,
            @RequestParam(required = false) Double maxSalary) {
        return employeeService.searchEmployees(name, designation, minSalary, maxSalary);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted Successfully");

    }



}

//controller layer-> the entity point for http request from client. It handles the request and send it to service and sends back a response

//@RestController-> @Controller+@RequestBody. Means this class handles RESTful HTTP request and returns data(usually json)

