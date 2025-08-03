package com.employe_management.Employee_management_system.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AttendanceDTO {
    @NotNull(message = "Employee ID is required")
    private Long employeeId;

}

//lombok generated boilerplate like: getter,setter,equals(), hashCode(), toString()
