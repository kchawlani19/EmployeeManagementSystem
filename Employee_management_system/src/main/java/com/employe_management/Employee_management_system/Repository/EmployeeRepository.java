package com.employe_management.Employee_management_system.Repository;

import com.employe_management.Employee_management_system.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


// JPA repositories(DAO layer)
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

//Interfaces in Spring Data JPA allow Spring to auto-generate code behind the scenes for common database tasks.
// jpaResponsitory is a spring data interface with built-in methods like:

// * save(), findAll(), findById(), deleteById()

// the employee is the entity, long is the id type

// purpose is to provide data access layer without writing SQL

//behind the scene spring boot+jpa+hibernate work together to generate sql queries and manage data using interface
//we don't wring any sql queries

