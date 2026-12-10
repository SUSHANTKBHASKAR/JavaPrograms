package org.example;

import java.util.Scanner;

public class JavaPracticeQuestion9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int Employee_Salary;
        int Employee_Experience;
        int Bonus_Percentage;
        int Additional_Bonus=2000;
        int Total_Bonus;
        int Final_Salary;

        System.out.println("Enter the Employee Salary: ");
        Employee_Salary= sc.nextInt();

        System.out.println("Enter the Employee Experience: ");
        Employee_Experience= sc.nextInt();

        if(Employee_Experience>=10){
            Bonus_Percentage = (Employee_Salary * 20)/100;

            if(Employee_Salary<20000){
                Total_Bonus = Bonus_Percentage+Additional_Bonus;
            }else {
                System.out.println("No Bonus Applied");
                Total_Bonus=Bonus_Percentage;
            }
            Final_Salary = Total_Bonus+Employee_Salary;
            System.out.println("Total Bonus is: ₹" + Total_Bonus);
            System.out.println("Employee Final Salary is : ₹"+ Final_Salary);
        } else if (Employee_Experience>=5 && Employee_Experience<=9) {
            Bonus_Percentage = (Employee_Salary * 10)/100;

            if(Employee_Salary<20000){
                Total_Bonus = Bonus_Percentage+Additional_Bonus;
            }else {
                System.out.println("No Bonus Applied");
                Total_Bonus=Bonus_Percentage;
            }
            Final_Salary = Total_Bonus+Employee_Salary;
            System.out.println("Total Bonus is: ₹" + Total_Bonus);
            System.out.println("Employee Final Salary is : ₹"+ Final_Salary);
        } else  {
            Bonus_Percentage = (Employee_Salary * 5)/100;

            if(Employee_Salary<20000){
                Total_Bonus = Bonus_Percentage+Additional_Bonus;
            }else {
                System.out.println("No Bonus Applied");
                Total_Bonus=Bonus_Percentage;
            }
            Final_Salary = Total_Bonus+Employee_Salary;
            System.out.println("Total Bonus is: ₹" + Total_Bonus);
            System.out.println("Employee Final Salary is : ₹"+ Final_Salary);
        }


    }
}
