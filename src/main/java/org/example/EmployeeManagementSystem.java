package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Employee {

    private int id;
    private String name;
    private String department;
    private double salary;
    private int experience;

    // Constructor
    public Employee(int id, String name, String department,
                    double salary, int experience) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.experience = experience;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getExperience() {
        return experience;
    }

    // toString()
    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Department: " + department +
                ", Salary: Rs. " + salary +
                ", Experience: " + experience + " years";
    }
}


public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Employee> employees = new ArrayList<>();

        // ==========================================
        // INPUT EMPLOYEE DETAILS
        // ==========================================

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details of Employee " + (i + 1));

            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            sc.nextLine(); // consume newline

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            System.out.print("Enter Experience in years: ");
            int experience = sc.nextInt();

            Employee employee = new Employee(
                    id,
                    name,
                    department,
                    salary,
                    experience
            );

            employees.add(employee);
        }


        // ==========================================
        // 1. PRINT ALL EMPLOYEES
        // ==========================================

        System.out.println("\n======================================");
        System.out.println("1. ALL EMPLOYEES");
        System.out.println("======================================");

        employees.stream()
                .forEach(System.out::println);


        // ==========================================
        // 2. SORT BY SALARY - ASCENDING
        // ==========================================

        System.out.println("\n======================================");
        System.out.println("2. SALARY - ASCENDING");
        System.out.println("======================================");

        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(System.out::println);


        // ==========================================
        // 3. SORT BY SALARY - DESCENDING
        // ==========================================

        System.out.println("\n======================================");
        System.out.println("3. SALARY - DESCENDING");
        System.out.println("======================================");

        employees.stream()
                .sorted(
                        Comparator.comparingDouble(Employee::getSalary)
                                .reversed()
                )
                .forEach(System.out::println);


        // ==========================================
        // 4. SORT BY NAME
        // ==========================================

        System.out.println("\n======================================");
        System.out.println("4. SORT BY NAME");
        System.out.println("======================================");

        employees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .forEach(System.out::println);


        // ==========================================
        // 5. SALARY > Rs. 60000
        // ==========================================

        System.out.println("\n======================================");
        System.out.println("5. EMPLOYEES WITH SALARY > Rs. 60000");
        System.out.println("======================================");

        employees.stream()
                .filter(employee -> employee.getSalary() > 60000)
                .forEach(System.out::println);


        // ==========================================
        // 6. EXPERIENCE > 5 YEARS
        // ==========================================

        System.out.println("\n======================================");
        System.out.println("6. EMPLOYEES WITH EXPERIENCE > 5 YEARS");
        System.out.println("======================================");

        employees.stream()
                .filter(employee -> employee.getExperience() > 5)
                .forEach(System.out::println);


        // ==========================================
        // 7. FIND LARGEST PAID EMPLOYEE
        // ==========================================

        System.out.println("\n======================================");
        System.out.println("7. HIGHEST PAID EMPLOYEE");
        System.out.println("======================================");

        Employee highestPaid = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);

        if (highestPaid != null) {
            System.out.println(highestPaid);
        } else {
            System.out.println("No employees found.");
        }


        // ==========================================
        // 8. FIND AVERAGE SALARY
        // ==========================================

        System.out.println("\n======================================");
        System.out.println("8. AVERAGE SALARY");
        System.out.println("======================================");

        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        System.out.println("Average Salary = Rs. " + averageSalary);


        // ==========================================
        // 9. COUNT EMPLOYEES IN IT DEPARTMENT
        // ==========================================

        System.out.println("\n======================================");
        System.out.println("9. EMPLOYEES IN IT DEPARTMENT");
        System.out.println("======================================");

        long itCount = employees.stream()
                .filter(employee ->
                        employee.getDepartment().equalsIgnoreCase("IT")
                )
                .count();

        System.out.println("Number of IT Employees = " + itCount);


        // ==========================================
        // 10. PRINT EMPLOYEE NAMES IN UPPERCASE
        // ==========================================

        System.out.println("\n======================================");
        System.out.println("10. EMPLOYEE NAMES IN UPPERCASE");
        System.out.println("======================================");

        employees.stream()
                .map(employee -> employee.getName().toUpperCase())
                .forEach(System.out::println);


        sc.close();
    }
}