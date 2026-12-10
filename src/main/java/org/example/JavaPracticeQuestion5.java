package org.example;

import java.util.Scanner;

public class JavaPracticeQuestion5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int radius;
        double area;
        System.out.println("Enter the Radius of Circle: ");
        radius = sc.nextInt();

        area = 3.14 * radius * radius;

        System.out.println("Area of Circle : "+area);

    }
}
