package org.example;

import java.util.Scanner;

public class JavaPracticequestion4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int  temperature;
        int  result;
        int choice;

        System.out.println("Temperature Convertor");
        System.out.println("1. Faherenheit to Celsius");
        System.out.println("2. Celsius to Faherenheit");
        System.out.println("Enter Your Choice: ");
        choice= sc.nextInt();
        System.out.println("Enter the temperature: ");
        temperature= sc.nextInt();
        if(choice==1){
            result=(temperature * 9 / 5) + 32;
            System.out.println("Temperature in Faherenheit: "+result);
        } else if (choice==2) {
            result=(temperature - 32) * 5 / 9;
            System.out.println("Temperature in Celsius: "+result);
        }else {
            System.out.println("Invalid Choice....");
        }
    }
}
