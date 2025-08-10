package com.employe_management.Employee_management_system.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AttendanceDTO {
    @NotNull(message = "Employee ID is required")
    private Long employeeId;

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
}

//lombok generated boilerplate like: getter,setter,equals(), hashCode(), toString()
