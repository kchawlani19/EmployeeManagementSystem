package com.employe_management.Employee_management_system.dto;

import com.employe_management.Employee_management_system.Model.WorkType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeDTO {

    @NotBlank(message="First name is required")
    private String firstName;

    @NotBlank(message="Last name is required")
    private String lastName;

    @Email(message="Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message="Mobile number is required")
    private String mobileNumber;

    @NotNull(message="Salary must not be null")
    @DecimalMin(value="0.0", message="salary must be positive")
    private Double salary;

    @NotBlank(message="Designation is required")
    private String designation;

    @NotNull(message="work type is required")
    private WorkType workType;

    private Long reoprtingManagerId;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public WorkType getWorkType() {
        return workType;
    }

    public void setWorkType(WorkType workType) {
        this.workType = workType;
    }

    public Long getReoprtingManagerId() {
        return reoprtingManagerId;
    }

    public void setReoprtingManagerId(Long reoprtingManagerId) {
        this.reoprtingManagerId = reoprtingManagerId;
    }
}


//DTO-> data transfer object. It's a plain java object that carries only the data needed for current api operation
//it is a safe trimmed down version of your entity customized for input/output

/*employee vs employeedto is employee is a db table whereas employeedto represent api request/response
employee is used by jpa/hibernate and employeedto is used by controller/service layer
employee purpose is used internally in backend to save and fetch data employeedto's purpose is used to communicate with clients safety


* */

