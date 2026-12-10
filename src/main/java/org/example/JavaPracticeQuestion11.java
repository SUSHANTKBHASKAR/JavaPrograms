package org.example;

import java.util.Scanner;

public class JavaPracticeQuestion11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int Unit_Consumed ;
        int Basic_Bill;
        int Final_Bill;
        int Surcharge;
        System.out.println("Enter Units Consumed: ");
        Unit_Consumed = sc.nextInt();

        if(Unit_Consumed<=100){
            Basic_Bill= Unit_Consumed * 5;
        } else if (Unit_Consumed>=101 && Unit_Consumed<=300) {
            Basic_Bill = (100 * 5) + ((Unit_Consumed-100)*7);
        }else{
            Basic_Bill = (100 * 5) + (200*7) +((Unit_Consumed-300)*10);
        }
        if(Basic_Bill>5000){
            Surcharge= (Basic_Bill * 5)/100;

        }else{
            Surcharge=0;
        }
        Final_Bill = Surcharge+Basic_Bill;
        System.out.println("******Bill Details*****");
        System.out.println("Units Consumed: "+ Unit_Consumed);
        System.out.println("Basic Bill: "+ Basic_Bill);
        System.out.println("Surcharge Amount: "+ Surcharge);
        System.out.println("Final Bill Amount : "+ Final_Bill);

    }
}
