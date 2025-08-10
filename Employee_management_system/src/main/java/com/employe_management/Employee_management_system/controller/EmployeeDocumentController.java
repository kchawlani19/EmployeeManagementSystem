package com.employe_management.Employee_management_system.controller;

import com.employe_management.Employee_management_system.Model.EmployeeDocument;
import com.employe_management.Employee_management_system.service.EmployeeDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/employee-documents")
public class EmployeeDocumentController {

    @Autowired
    private EmployeeDocumentService documentService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadDocument(
            @RequestParam Long employeeId,
            @RequestParam String documentType,
            @RequestParam MultipartFile file
            ){
        try{
            EmployeeDocument savedDoc=documentService.uploadDocument(employeeId,documentType, file);
            return ResponseEntity.ok("Document upload successfully with id: "+savedDoc.getId());

        }
        catch(IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());

        } catch(Exception e){
            return ResponseEntity.internalServerError().body("Error uploading document");

        }
    }
    @GetMapping("/employee/{employeeId}")
    public List<EmployeeDocument> getDocumentsByEmployee(@PathVariable Long employeeId) {
        return documentService.getDocumentsByEmployeeId(employeeId);

    }

    @GetMapping("/{documentId}")
    public ResponseEntity<byte[]> downloadDocument(@PathVariable Long documentId){
        EmployeeDocument doc = documentService.getDocumentsByEmployeeId(documentId)
                .stream()
                .filter(d-> d.getId().equals(documentId))
                .findFirst()
                .orElse(null);

        if(doc==null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(doc.getContentType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=\"" + doc.getFileName() +"\"")
                .body(doc.getFileData());


    }

    @DeleteMapping("/{documentId}")
    public ResponseEntity<String> deleteDocument(@PathVariable Long documentId) {
        documentService.deleteDocument(documentId);
        return ResponseEntity.ok("Document deleted successfully");
    }

}

