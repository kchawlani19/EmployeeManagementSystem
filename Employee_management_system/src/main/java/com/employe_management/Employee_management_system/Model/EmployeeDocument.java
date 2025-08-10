package com.employe_management.Employee_management_system.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="employee_documents")
public class EmployeeDocument
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;

    private String documentType;

    @Lob
    private byte[] fileData;

    private String fileName;

    private String contentType;


}
