package com.employe_management.Employee_management_system.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.Objects;
// entity classes (mapped to DB)

@Data
@Entity  // marks the class as jpa entity (mapped to table)
@Table(name="employees")    //custom table name is the db
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //auto generates unique value using mysql auto-increment
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private Double salary;
    private String designation;
    @Enumerated(EnumType.STRING)  //stores enum as text in DB(full_time,Contract)
    private WorkType workType;
    private Long reportingManagerId;

    private String profilePicturePath;
    private String resumePath;
    private String certificatePath;


    public Employee() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Long getReportingManagerId() {
        return reportingManagerId;
    }

    public void setReportingManagerId(Long reportingManagerId) {
        this.reportingManagerId = reportingManagerId;
    }

    public Employee(String firstName, String lastName, String email, String mobileNumber, Double salary, String designation, WorkType workType, Long reportingManagerId){
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
        this.mobileNumber=mobileNumber;
        this.salary=salary;
        this.designation=designation;
        this.workType=workType;
        this.reportingManagerId=reportingManagerId;


    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;
        Employee employee=(Employee) o;
        return Objects.equals(id,employee.id) && Objects.equals(email,employee.email);
    }

    //two employees equal if they have same id and email.

    @Override
    public int hashCode() {
        return Objects.hash(id,email);
    }

    @Override
    public String toString() {
        return "Employee{"+
                "id="+id+
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", salary=" + salary +
                ", designation='" + designation + '\'' +
                ", workType=" + workType +
                ", reportingManagerId=" + reportingManagerId +
                '}';
    }
}

//purpose of all annotation used in to represent employee data as java object + enforce constraints.
// toString(), hashCode(), equal()

//no arg-constructor is used here because it is required by JPA nd frameworks like springs
//when jpa fetches records from the db, it create an empty objects and sets value later via setters.

//parmaeterized: When you want to manually create an object with values (in code or test cases)
//
//Saves time vs setting each value one by one



//spring profile
