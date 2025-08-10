package com.employe_management.Employee_management_system.Repository;

import com.employe_management.Employee_management_system.Model.EmployeeDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeDocumentRepository extends JpaRepository<EmployeeDocument,Long> {

    List<EmployeeDocument> findByEmployeeId(Long employeeId);



}
