package org.example;

import java.util.Scanner;

public class JavaPracticequestion1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name;
        int age;
        String course;
        double marks;

        System.out.print("Enter the name: ");
        name= sc.nextLine();

        System.out.print("Enter Age: ");
        age= sc.nextInt();

        System.out.print("Enter Course: ");
        course= sc.nextLine();

        System.out.print("Enter the Marks: ");
        marks= sc.nextDouble();

        System.out.println("=====STUDENT DETAILS=====");
        System.out.println("Name of Student: "+ name);
        System.out.println("Age of Student: "+age);
        System.out.println("Course of Student: "+course);
        System.out.println("Marks of Student: "+marks);

    }
}
