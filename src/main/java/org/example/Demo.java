package org.example;

import java.util.Scanner;

class Information {
    String name;
    String desi;
    int age;
    int salary;
    Information(String name, String desi, int age , int salary){
        this.name=name;
        this.desi=desi;
        this.age=age;
        this.salary=salary;
    }
    public void disp(){
        System.out.println("---INFORMATION----");
        System.out.println("Name: "+name);
        System.out.println("Designation: "+desi);
        System.out.println("Age: "+age);
        System.out.println("salary: "+salary);
    }
}
class Demo{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String name;
        String desi;
        int age;
        int salary;
        System.out.println("Enter the name:");
        name= scanner.nextLine();
        System.out.println("Enter the Designation:");
        desi= scanner.nextLine();
        System.out.println("Enter the Age:");
        age= scanner.nextInt();
        System.out.println("Enter the Salary:");
        salary= scanner.nextInt();

        Information information = new Information(name,desi,age,salary);
        information.disp();
    }
}

