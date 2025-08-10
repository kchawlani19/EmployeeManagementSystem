package com.employe_management.Employee_management_system.service;

import com.employe_management.Employee_management_system.Model.Employee;
import com.employe_management.Employee_management_system.dto.EmployeeDTO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeService  {

    Employee createEmployee(EmployeeDTO dto);
    Employee updateEmployee(Long id, EmployeeDTO dto);
    Employee getEmployeeById(Long id);
    List<Employee> getAllEmployees();
    void deleteEmployee(Long id);
    List<Employee> searchEmployees(String name, String designation, Double minSalary, Double maxSalary);


}

//business logic interface
// this declares as blueprint which lists what actions your service must perform but not how
/*Client (Postman or frontend)
   ⬇️ JSON body (EmployeeDTO)
Controller → @PostMapping("/employees")
   ⬇️
EmployeeServiceImpl.createEmployee(dto)
   ⬇️
Maps DTO → Entity → Saves via Repository
   ⬇️
Returns saved Employee
* */
//it promotes loose coupling, easy to test the service layeR
//hides how operations are implemented from the controller
