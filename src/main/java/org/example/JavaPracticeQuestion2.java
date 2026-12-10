package org.example;

import java.util.Scanner;

public class JavaPracticeQuestion2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int EmployeeId;
        String name;
        String department;
        float salary;

        System.out.print("Enter the Employee id: ");
        EmployeeId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter the Employee Name: ");
        name=sc.nextLine();

        System.out.print("Enter the Employee Department: ");
        department= sc.nextLine();

        System.out.print("Enter the Salary: ");
        salary = sc.nextFloat();

        System.out.println("====Employee Details====");
        System.out.println("Employee Id: "+EmployeeId);
        System.out.println("Employee Name: "+name);
        System.out.println("Employee Department: "+department);
        System.out.println("Employee Salary: "+salary);

    }
}
