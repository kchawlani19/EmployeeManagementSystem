package com.employe_management.Employee_management_system.service.impl;


import com.employe_management.Employee_management_system.Model.Employee;
import com.employe_management.Employee_management_system.Repository.EmployeeRepository;
import com.employe_management.Employee_management_system.dto.EmployeeDTO;
import com.employe_management.Employee_management_system.exception.EmployeeNotFoundException;
import com.employe_management.Employee_management_system.service.EmployeeService;
import jakarta.transaction.Transactional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//implementation of business logic
@Service   //declares this class as a business logic bean
public class EmployeeServiceImpl  implements EmployeeService {

    private static final Logger logger= LogManager.getLogger(EmployeeServiceImpl.class);

    @Autowired   //spring injects EmployeeRepository so don't need to instantiate
    private EmployeeRepository employeeRepository;


    @Override
    public List<Employee> searchEmployees(String name, String department, Double minSalary, Double maxSalary) {
        return employeeRepository.findByFilters(name, department, minSalary, maxSalary);
    }


    private Employee mapDtoToEntity(EmployeeDTO dto){
       return new Employee(
               dto.getFirstName(),
               dto.getLastName(),
               dto.getEmail(),
               dto.getMobileNumber(),
               dto.getSalary(),
               dto.getDesignation(),
               dto.getWorkType(),
               dto.getReoprtingManagerId()
       );
   }
   /*Converts an EmployeeDTO (safe input from user) into an Employee entity.
    This mapping ensures that only validated fields are used for persistence.
   */

   @Override
   @Transactional //makes it single db transaction. If saving fails-> DB roll back-> no partial data
    public Employee createEmployee(EmployeeDTO dto){
       try{
           return employeeRepository.save(mapDtoToEntity(dto));
       }
       catch(Exception e){
           throw new RuntimeException("Error saving employee: "+e.getMessage());

       }
   }

   @Override
    @Transactional
    public Employee updateEmployee(Long id, EmployeeDTO dto){
       logger.info("Updating employee id {}", id);
       Employee existing = getEmployeeById(id);
       existing.setFirstName(dto.getFirstName());
       existing.setLastName(dto.getLastName());
       existing.setEmail(dto.getEmail());
       existing.setMobileNumber(dto.getMobileNumber());
       existing.setSalary(dto.getSalary());
       existing.setDesignation(dto.getDesignation());
       existing.setWorkType(dto.getWorkType());
       existing.setReportingManagerId(dto.getReoprtingManagerId());
       return employeeRepository.save(existing);
   }

   @Override
    public Employee getEmployeeById(Long id){
       logger.debug("Fetching employee by id {}", id);
       return employeeRepository.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Employee not found with ID:"+id));

   }

   @Override
    public List<Employee> getAllEmployees(){
       logger.debug("Fetching all employees");
       return employeeRepository.findAll();
   }

   @Override
    public void deleteEmployee(Long id){
       try{
           logger.info("Deleting employee id {}", id);
           if(!employeeRepository.existsById(id)){
               throw new EmployeeNotFoundException("Employee not found with id: "+id);

           }
           employeeRepository.deleteById(id);
       }
       catch(Exception e){
           throw new RuntimeException("Error deleting employee: "+e.getMessage());

       }
   }
}

//@transactional -> ensures db operations are executed in a single transaction. Rolls back on failure
//@service tells springs boot that this class is a service layer component. Automatically scanned and manged by spring container. Can inject is in controllers using @Autowired

// needed employeeRepository to interact with database
// @Autowired tells the spring to inject actual object here(no need to new it)
//called as DI and spring manages it automatically



