package org.example;

import java.util.Scanner;

public class Fibonacci {
    int n;
    public void calculate(int n){
        int a=0;
        int b=1;
        System.out.print(a+" ");
        System.out.print(b+" ");
        for(int i=3;i<=n;i++){
            int c=a+b;

            System.out.print(c+" ");
            a=b;
            b=c;
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter the number of how many terms:");
        n= sc.nextInt();
        Fibonacci fibonacci = new Fibonacci();
        fibonacci.calculate(n);
    }
}
