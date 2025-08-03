package com.employe_management.Employee_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceResponseDTO {

    private Long id;
    private Long employeeId;
    private LocalDate date;
    private LocalDateTime punchInTime;
    private LocalDateTime punchOutTime;
    private long totalHours;




}
