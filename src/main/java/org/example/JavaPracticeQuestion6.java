package org.example;

import java.util.Scanner;

public class JavaPracticeQuestion6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int basic_Salary;
        int hra_per;
        int da_per;
        int gross_salary;

        System.out.print("Enter Basic Salary: ");
        basic_Salary = sc.nextInt();

        System.out.print("Enter the HRA Percentage (%) : ");
        hra_per= sc.nextInt();


        System.out.print("Enter the DA Percentage (%) : ");
        da_per = sc.nextInt();



        int hra= basic_Salary * hra_per /100;
        int da = basic_Salary * da_per /100;
        gross_salary = basic_Salary + hra + da;

        System.out.println("========SALARY DETAILS SLIP========");

        System.out.println("Basic Salary: " + " ₹ "+basic_Salary);
        System.out.println("HRA Amount: " + " ₹ " + hra);
        System.out.println("DA Amount: " + " ₹ " +da);
        System.out.println("Gross Salary: " + " ₹ " +gross_salary);
    }
}
