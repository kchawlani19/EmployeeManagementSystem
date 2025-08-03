package com.employe_management.Employee_management_system.exception;

public class AttendanceAlreadyExistsException extends RuntimeException{
    public AttendanceAlreadyExistsException(String msg){
        super(msg);
    }
}
