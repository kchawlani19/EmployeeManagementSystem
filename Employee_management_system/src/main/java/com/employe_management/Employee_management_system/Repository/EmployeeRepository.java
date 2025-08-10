package com.employe_management.Employee_management_system.Repository;

import com.employe_management.Employee_management_system.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


// JPA repositories(DAO layer)
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);

    List<Employee> findByDesignationContainingIgnoreCase(String designation);

    @Query("SELECT e FROM Employee e WHERE e.salary BETWEEN :minSalary AND :maxSalary")
    List<Employee> findBySalaryRange(@Param("minSalary") Double minSalary, @Param("maxSalary") Double maxSalary);

    @Query("SELECT e FROM Employee e " +
            "WHERE (:name IS NULL OR LOWER(CONCAT(e.firstName, ' ', e.lastName)) LIKE LOWER(CONCAT('%', :name, '%'))) " +
            "AND (:department IS NULL OR LOWER(e.designation) LIKE LOWER(CONCAT('%', :department, '%'))) " +
            "AND (:minSalary IS NULL OR e.salary >= :minSalary) " +
            "AND (:maxSalary IS NULL OR e.salary <= :maxSalary)")
    List<Employee> findByFilters(@Param("name") String name,
                                 @Param("department") String department,
                                 @Param("minSalary") Double minSalary,
                                 @Param("maxSalary") Double maxSalary);





}

//Interfaces in Spring Data JPA allow Spring to auto-generate code behind the scenes for common database tasks.
// jpaResponsitory is a spring data interface with built-in methods like:

// * save(), findAll(), findById(), deleteById()

// the employee is the entity, long is the id type

// purpose is to provide data access layer without writing SQL

//behind the scene spring boot+jpa+hibernate work together to generate sql queries and manage data using interface
//we don't wring any sql queries

