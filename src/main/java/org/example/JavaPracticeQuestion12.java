package org.example;

import java.util.Scanner;

public class JavaPracticeQuestion12 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int age;
        String day_week;
        int ticket_price;
        int discounted_price;
        int additional_discount;
        int Final_Price;
        System.out.println("Enter The Age : ");
        age= sc.nextInt();
        sc.nextLine();

        System.out.println("Enter day_week: ");
        day_week= sc.nextLine();

        System.out.println("Enter The Ticket Price: ");
        ticket_price= sc.nextInt();

        if(age<13){
            discounted_price= (ticket_price * 50)/100;
            Final_Price = ticket_price-discounted_price;
        } else if (age>=60) {
            discounted_price=(ticket_price * 30)/100;
            Final_Price = ticket_price-discounted_price;
        }else {
            discounted_price=0;
            Final_Price=ticket_price;
            System.out.println("No Discount Applicable this age persons...");
            System.out.println("Discounted Price: "+discounted_price);
            System.out.println("Your Final Ticket price is : "+ Final_Price);
        }
        if(day_week.equalsIgnoreCase("Wednesday")){
            additional_discount=(Final_Price *20)/100;
            Final_Price=Final_Price-additional_discount;
            System.out.println("Wednesday Discount applied");
        }else {
            additional_discount=0;
        }
        System.out.println("Age Discount: " + discounted_price);
        System.out.println("Wednesday Discount: " + additional_discount);
        System.out.println("Your Final Ticket Price is: ₹" + Final_Price);

    }
}
