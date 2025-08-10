package com.employe_management.Employee_management_system.controller;

import com.employe_management.Employee_management_system.dto.AttendanceDTO;
import com.employe_management.Employee_management_system.dto.AttendanceResponseDTO;
import com.employe_management.Employee_management_system.service.AttendanceService;
import com.employe_management.Employee_management_system.service.impl.AttendanceServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService service;

    @PostMapping("/punch-in")
    public ResponseEntity<AttendanceResponseDTO> punchIn(@Valid @RequestBody AttendanceDTO dto){
        return ResponseEntity.ok(service.punchIn(dto));
    }

    @PostMapping("/punch-out")
    public ResponseEntity<AttendanceResponseDTO> punchOut(@RequestBody @Valid AttendanceDTO dto){
        return ResponseEntity.ok(service.punchOut(dto));

    }

    @GetMapping
    public ResponseEntity<List<AttendanceResponseDTO>> getAll(){
        return ResponseEntity.ok(service.getAllAttendance());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttendanceResponseDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(service.getAttendanceById(id));

    }
}
