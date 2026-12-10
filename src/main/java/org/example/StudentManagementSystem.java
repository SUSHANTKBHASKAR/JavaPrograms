package org.example;

import java.util.*;
import java.util.stream.Collectors;

class Student {

    private int id;
    private String name;
    private double marks;
    private String course;

    // Constructor
    public Student(int id, String name, double marks, String course) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.course = course;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public String getCourse() {
        return course;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Marks: " + marks +
                ", Course: " + course;
    }
}

public class StudentManagementSystem {

    public static void main(String[] args) {

        // Creating student objects
        List<Student> students = Arrays.asList(
                new Student(101, "Rahul", 85, "Java"),
                new Student(102, "Aman", 72, "Python"),
                new Student(103, "Priya", 91, "Java"),
                new Student(104, "Neha", 35, "JavaScript"),
                new Student(105, "Rohit", 65, "Python"),
                new Student(106, "Sneha", 78, "Java"),
                new Student(107, "Vikas", 28, "Python")
        );


        // 1. Print all students
        System.out.println("1. ALL STUDENTS");
        students.stream()
                .forEach(student -> System.out.println(student));


        // 2. Students scoring more than 75
        System.out.println("\n2. STUDENTS SCORING MORE THAN 75");
        students.stream()
                .filter(student -> student.getMarks() > 75)
                .forEach(student -> System.out.println(student));


        // 3. Failed students (marks < 40)
        System.out.println("\n3. FAILED STUDENTS");
        students.stream()
                .filter(student -> student.getMarks() < 40)
                .forEach(student -> System.out.println(student));


        // 4. Find topper
        System.out.println("\n4. TOPPER");

        Student topper = students.stream()
                .max(Comparator.comparingDouble(student -> student.getMarks()))
                .orElse(null);

        System.out.println(topper);


        // 5. Find average marks
        System.out.println("\n5. AVERAGE MARKS");

        double averageMarks = students.stream()
                .mapToDouble(student -> student.getMarks())
                .average()
                .orElse(0);

        System.out.println("Average Marks = " + averageMarks);


        // 6. Sort students by name
        System.out.println("\n6. STUDENTS SORTED BY NAME");

        students.stream()
                .sorted(Comparator.comparing(student -> student.getName()))
                .forEach(student -> System.out.println(student));


        // 7. Sort students by marks
        System.out.println("\n7. STUDENTS SORTED BY MARKS");

        students.stream()
                .sorted(Comparator.comparingDouble(student -> student.getMarks()))
                .forEach(student -> System.out.println(student));
    }
}