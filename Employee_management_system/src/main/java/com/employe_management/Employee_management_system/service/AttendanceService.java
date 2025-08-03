package com.employe_management.Employee_management_system.service;

import com.employe_management.Employee_management_system.dto.AttendanceDTO;
import com.employe_management.Employee_management_system.dto.AttendanceResponseDTO;

import java.util.List;

public interface AttendanceService {

    AttendanceResponseDTO punchIn(AttendanceDTO dto);
    AttendanceResponseDTO punchOut(AttendanceDTO dto);
    AttendanceResponseDTO getAttendanceById(Long id);
    List<AttendanceResponseDTO> getAllAttendance();

}
