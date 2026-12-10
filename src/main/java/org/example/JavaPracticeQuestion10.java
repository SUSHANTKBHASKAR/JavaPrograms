package org.example;

import java.util.Scanner;

public class JavaPracticeQuestion10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int Shopping_Amount;
        String Membership_Status;
        int Normal_Discount;
        int Premium_Discount;
        int Total_Discount;
        int Final_Amount;
        System.out.println("Enter the Shopping Amount: ");
        Shopping_Amount= sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your Membership Status(Premium / Regular): ");
        Membership_Status= sc.nextLine();

        if(Shopping_Amount>=10000){
            Normal_Discount = (Shopping_Amount * 20)/100;
            if(Membership_Status.equalsIgnoreCase("Premium")){
                System.out.println("Additional 5 % premium discount is applied");
                Premium_Discount = (Shopping_Amount * 5)/100;
                Total_Discount = Normal_Discount+Premium_Discount;
                System.out.println("Premium Discount: "+Premium_Discount);
            }else{
                System.out.println("Regular member - No additional discount");
                Total_Discount = Normal_Discount;
                System.out.println("Total Discount: "+Total_Discount);
            }
            Final_Amount = Shopping_Amount - Total_Discount;
            System.out.println("Final Amount : "+ Final_Amount );
        } else if (Shopping_Amount>=5000 && Shopping_Amount<=9999) {
            Normal_Discount = (Shopping_Amount * 10)/100;

            if(Membership_Status.equalsIgnoreCase("Premium")){
                System.out.println("Additional 5 % premium discount is applied");
                Premium_Discount = (Shopping_Amount * 5)/100;
                Total_Discount = Normal_Discount+Premium_Discount;
                System.out.println("Premium Discount: "+Premium_Discount);
            }else{
                System.out.println("Regular member - No additional discount");
                Total_Discount = Normal_Discount;
                System.out.println("Total Discount: "+Total_Discount);
            }
            Final_Amount = Shopping_Amount - Total_Discount;
            System.out.println("Final Amount : "+ Final_Amount );
        }else {
            if(Membership_Status.equalsIgnoreCase("Premium")){
                System.out.println("Additional 5 % premium discount is applied");
                Premium_Discount = (Shopping_Amount * 5)/100;
                Total_Discount=Premium_Discount;
                Final_Amount= Shopping_Amount -Total_Discount;
                System.out.println("Premium Discount: "+Premium_Discount);
                System.out.println("Final Amount: "+Final_Amount);
            }else{
                System.out.println("Regular member - No Discount Applicable");
                Total_Discount=0;
                Final_Amount = Shopping_Amount;
                System.out.println("Total Discount: "+ Total_Discount);
                System.out.println("Final Amount: "+ Final_Amount);
            }
        }
    }
}
