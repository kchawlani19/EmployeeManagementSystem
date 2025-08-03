package com.employe_management.Employee_management_system.Repository;

import com.employe_management.Employee_management_system.Model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository <Attendance,Long> {

    Optional<Attendance> findByEmployeeIdAndDate(Long employeeId, LocalDate date);
    // to find  attendace record where both employeeId and date match the provided values
    //optional<attendance> means if the attendance record found, return it.
    //if not found, return empty, so no null pointer error


}
