package com.employe_management.Employee_management_system.service;

import com.employe_management.Employee_management_system.Model.EmployeeDocument;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface EmployeeDocumentService {

    EmployeeDocument uploadDocument(Long employeeId, String documentType, MultipartFile file) throws Exception;
   // EmployeeDocument saveDocument(EmployeeDocument document);

    List<EmployeeDocument> getDocumentsByEmployeeId(Long employeeId);
    void deleteDocument(Long documentId);
}
