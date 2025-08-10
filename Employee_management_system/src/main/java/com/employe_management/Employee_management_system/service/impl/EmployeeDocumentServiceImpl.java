package com.employe_management.Employee_management_system.service.impl;

import com.employe_management.Employee_management_system.Model.EmployeeDocument;
import com.employe_management.Employee_management_system.Repository.EmployeeDocumentRepository;
import com.employe_management.Employee_management_system.service.EmployeeDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

@Service
public class EmployeeDocumentServiceImpl implements EmployeeDocumentService {

    private static final List<String> ALLOWED_TYPES= Arrays.asList("PAN","AADHAR","OTHER");
    private static final List<String> ALLOWED_CONTENT_TYPES=Arrays.asList("image/jpeg","image/png","application/pdf");

    private static final long MAX_FILE_SIZE = 1*1024*1024;

    @Autowired
    private EmployeeDocumentRepository documentRepository;

    @Override
    public EmployeeDocument uploadDocument(Long employeeId,String documentType, MultipartFile file) throws Exception {

        if(!ALLOWED_TYPES.contains(documentType.toUpperCase())) {
            throw new IllegalArgumentException("unsupported document type: "+documentType);

        }
        if(file.getSize() > MAX_FILE_SIZE){
            throw new IllegalArgumentException("File size exceeds max limit of 1 MB");

        }
        if(!ALLOWED_CONTENT_TYPES.contains(file.getContentType())) {
            throw new IllegalArgumentException("Unsupported File types : " + file.getContentType());

        }

        EmployeeDocument doc=new EmployeeDocument();
        doc.setEmployeeId(employeeId);
        doc.setDocumentType(documentType.toUpperCase());
        doc.setFileName(file.getOriginalFilename());
        doc.setContentType(file.getContentType());

        return documentRepository.save(doc);

    }

    @Override
    public List<EmployeeDocument> getDocumentsByEmployeeId(Long employeeId){
        return documentRepository.findByEmployeeId(employeeId);

    }

    @Override
    public void deleteDocument(Long documentId) {
        documentRepository.deleteById(documentId);
    }

}
