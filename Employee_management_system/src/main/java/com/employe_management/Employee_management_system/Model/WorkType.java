package com.employe_management.Employee_management_system.Model;

public enum WorkType {

    FULL_TIME,
    PART_TIME,
    CONTRACT;
}

/*
enum is enumeration a special java data type
it's sued to define a set of constant value that a variable only can take
WorkType workType=WorkType.FULL_TIME; this restricts value to only listed ones.
you cannot assign a random string or number

Why Use an Enum?
Prevents invalid values: You can’t assign "Freelancer" accidentally.

Easier to use in condition checks:

* */