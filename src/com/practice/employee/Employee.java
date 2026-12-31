package com.practice.employee;

public class Employee {

    private int employeeId;
    private String name;
    private String department;
    private Double salary;

    public Employee(int employeeId, String name, String department, Double salary){
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName(){
        return name;
    }

    public String getDepartment(){
        return department;
    }

    public Double getSalary(){
        return salary;
    }

    public void setSalary(Double salary){
        this.salary = salary;
    }
}
