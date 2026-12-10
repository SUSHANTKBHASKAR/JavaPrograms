package org.example;

import java.util.Scanner;

public class Factorial {
    public int calculate(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        System.out.println("Factorial of "+n+" is: "+fact);
        return fact;

    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.println("Enter the number for the factorial: ");
        n= sc.nextInt();
        Factorial fa = new Factorial();
        fa.calculate(n);
    }
}
