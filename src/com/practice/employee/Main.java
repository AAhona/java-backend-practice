package com.practice.employee;

public class Main {
    public static void main(String[] args){
        EmployeeManager employeeManager = new EmployeeManager();

        employeeManager.addEmployee(101,"Alice","Engineering",80000D);
        employeeManager.addEmployee(102,"Bob","HR",50000D);
        employeeManager.addEmployee(103,"Charlie","Engineering",95000D);
        employeeManager.addEmployee(104,"David","Finance",65000D);
        employeeManager.addEmployee(105,"Eve","Engineering",75000D);

        System.out.println("Employees of engineering department----");
        employeeManager.findEmployeesByDepartment("Engineering");

        System.out.println("--------------------------------");

        employeeManager.findHighestPayingEmployee();

        System.out.println(employeeManager.countEmployeesInEachDepartment());

        employeeManager.findEmployee(101);

        employeeManager.display();

        employeeManager.findAverageSalary();

        employeeManager.findEmployeesGreaterThanSalary(70000D);

        employeeManager.findSortedEmployeeBasedOnSalary();
    }
}
