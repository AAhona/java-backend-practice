package com.practice.employee;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeManager {
    private List<Employee> employees = new ArrayList<>();

    //Add an employee
    public void addEmployee(int employeeId, String name, String department, Double salary){

        boolean exists = employees.stream().anyMatch(e -> e.getEmployeeId() == employeeId);
        if(exists){
            throw new InvalidEmployeeException("Employee already exists in our system.");
        }

        Employee newEmployee = new Employee(employeeId,name,department,salary);

        employees.add(newEmployee);
        System.out.println("Successfully added employee with id "+employeeId);
    }

    //Update an employee salary using their ID
    public void updateSalary(int id, Double salary){
        Employee employee = findEmployee(id);
        if(salary == null || !Double.isFinite(salary) || salary <= 0){
            throw new InvalidEmployeeException("Salary must be positive");
        }

        employee.setSalary(salary);

        System.out.print("Successfully updated the salary for employee "+id);
    }

    //Delete an Employee by their id
    public void delete(int id){
        Employee employee = findEmployee(id);
        employees.remove(employee);

        System.out.println("Employee is removed successfully with id "+id);
    }

    //Find an Employee using their id
    public Employee findEmployee(int id){
        Optional<Employee> employeeOptional = employees.stream().filter(e->e.getEmployeeId()==id).findFirst();
        if(employeeOptional.isEmpty()){
            throw new InvalidEmployeeException("Employees not found");
        }
        return employeeOptional.get();
    }

    //Display all Employyes
    public void display(){
        employees.stream()
                .map(Employee::getName)
                .forEach(System.out::println);
    }

    //Find all Employees belong to a particular department
    public void findEmployeesByDepartment(String department){
        employees.stream().filter(e->Objects.equals(e.getDepartment(),department)).map(Employee::getName).forEach(System.out::println);
    }

    //Find Highest paying employee
    public void findHighestPayingEmployee(){
        Employee employee = employees.stream().max(Comparator.comparingDouble(Employee::getSalary)).orElseThrow(()->new InvalidEmployeeException("No employees exists"));
        System.out.println(employee.getName() + " - " +employee.getSalary());
    }

    //Find Employees earning more than a given salary
    public void findEmployeesGreaterThanSalary(Double salary){
        employees.stream().filter(e->e.getSalary()>salary)
                .map(Employee::getName)
                .forEach(System.out::println);
    }

    //Sort employees based on their salary
    public void findSortedEmployeeBasedOnSalary(){
        employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .map(Employee::getName)
                .forEach(System.out::println);
    }

    //calculate the average salary of each employee
    public void findAverageSalary(){
        Double avg =  employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElseThrow(() -> new InvalidEmployeeException("No employees exist"));

        System.out.println("The Average salary is: "+avg);
    }

    public Map<String,Long> countEmployeesInEachDepartment(){

        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.counting()));

    }
}




















