package com.employe_management.Employee_management_system.service.impl;

import com.employe_management.Employee_management_system.Model.Attendance;
import com.employe_management.Employee_management_system.Repository.AttendanceRepository;
import com.employe_management.Employee_management_system.Repository.EmployeeRepository;
import com.employe_management.Employee_management_system.dto.AttendanceDTO;
import com.employe_management.Employee_management_system.dto.AttendanceResponseDTO;
import com.employe_management.Employee_management_system.exception.AttendanceAlreadyExistsException;
import com.employe_management.Employee_management_system.exception.EmployeeNotFoundException;
import com.employe_management.Employee_management_system.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository repository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public AttendanceResponseDTO punchIn(AttendanceDTO request){
        Long employeeId = request.getEmployeeId();
        LocalDate today = LocalDate.now();
        Optional<Attendance> existing = repository.findByEmployeeIdAndDate(employeeId, today);

        if (existing.isPresent()) {
            Attendance existingAttendance = existing.get();

            // If punch-out is done, allow new punch-in (create a new record)
            if (existingAttendance.getPunchOutTime() == null) {
                throw new RuntimeException("Already punched in today and not punched out yet.");
            }
        }

        Attendance attendance = new Attendance();
        attendance.setEmployeeId(employeeId);
        attendance.setDate(today);
        attendance.setPunchInTime(LocalDateTime.now());

        Attendance saved = repository.save(attendance);
        return mapToDTO(saved);

    }

    @Override
    public AttendanceResponseDTO punchOut(AttendanceDTO dto){
        LocalDate today = LocalDate.now();
        Long employeeId= dto.getEmployeeId();
        Attendance attendance = repository.findByEmployeeIdAndDate(employeeId, today)
                .orElseThrow(() -> new RuntimeException("Punch-in required before punch-out."));

        if (attendance.getPunchOutTime() != null) {
            throw new RuntimeException("Already punched out today.");
        }

        attendance.setPunchOutTime(LocalDateTime.now());

        Attendance updated = repository.save(attendance);
        return mapToDTO(updated);

    }

    @Override
    public List<AttendanceResponseDTO> getAllAttendance() {
        return repository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AttendanceResponseDTO getAttendanceById(Long id){
        return mapToDTO(repository.findById(id).orElseThrow(()-> new RuntimeException("Attendance not found")));

    }
    private AttendanceResponseDTO mapToDTO(Attendance attendance) {
        AttendanceResponseDTO dto = new AttendanceResponseDTO();
        dto.setId(attendance.getId());
        dto.setEmployeeId(attendance.getEmployeeId());
        dto.setDate(attendance.getDate());
        dto.setPunchInTime(attendance.getPunchInTime());
        dto.setPunchOutTime(attendance.getPunchOutTime());

        if (attendance.getPunchInTime() != null && attendance.getPunchOutTime() != null) {
            Duration duration = Duration.between(attendance.getPunchInTime(), attendance.getPunchOutTime());
            dto.setTotalHours(duration.toMinutes()); // Set as long (total minutes)
        } else {
            dto.setTotalHours(0L); // Default value if not available
        }

        return dto;
    }

}
