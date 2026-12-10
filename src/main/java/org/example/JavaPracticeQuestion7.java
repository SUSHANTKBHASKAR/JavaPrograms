package org.example;

import java.util.Scanner;

public class JavaPracticeQuestion7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int number1;
        int number2;
        int number3;
        System.out.println("Enter the Number 1: ");
        number1 = sc.nextInt();

        System.out.println("Enter the Number 2: ");
        number2 = sc.nextInt();

        System.out.println("Enter The Number 3: ");
        number3 = sc.nextInt();

        if(number1 > number2 && number1>number3){
            System.out.println(number1 + " is Greater");
        } else if (number2>number1 && number2>number1) {
            System.out.println(number2 + " is Greater");
        }else {
            System.out.println(number3 + " is Greater");
        }

    }
}
