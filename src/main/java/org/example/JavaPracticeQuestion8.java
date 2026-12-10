package org.example;

import java.util.Scanner;

public class JavaPracticeQuestion8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int balance = 10000;
        int choice;
        int amount;
        int correct_Pin=1234;
        int entered_Pin;
        int max_attempts=0;

        boolean login =false;
        while(max_attempts < 3 && !login){

            System.out.println("ENTER YOUR ATM PIN");
            entered_Pin = sc.nextInt();


            if(entered_Pin == correct_Pin){
                login = true;
                do {
                    System.out.println("-----WELCOME TO BANK OF BARODA ATM-----");
                    System.out.println("1. CHECK BALANCE");
                    System.out.println("2. DEPOSIT MONEY");
                    System.out.println("3. WITHDRAW MONEY ");
                    System.out.println("4. EXIT");
                    System.out.println("ENTER YOUR CHOICE: ");
                    choice = sc.nextInt();

                    if(choice==1){
                        System.out.println("YOUR CURRENT BANK BALANCE IS : "+ balance);
                    } else if (choice==2) {
                        System.out.println("******WELCOME TO DEPOSIT MONEY FEATURE******");
                        System.out.println("ENTER THE AMOUNT TO BE DEPOSITED : ");
                        amount= sc.nextInt();
                        if(amount<=0){
                            System.out.println("INVALID AMOUNT");
                        }else {
                            balance=balance+amount;
                            System.out.println("------AMOUNT DEPOSITED SUCCESSFULLY-----");
                            System.out.println("YOUR NEW BALANCE IS : "+ balance);
                        }

                    } else if (choice==3) {
                        System.out.println("******WELCOME TO WITHDRAW MONEY FEATURE******");
                        System.out.println("ENTER THE AMOUNT TO WITHDRAW : ");
                        amount= sc.nextInt();

                        if (amount<=0){
                            System.out.println("INVALID AMOUNT");
                        } else if (amount > balance) {
                            System.out.println("SORRY YOUR WITHDRAW AMOUNT IS GREATER THAN YOUR BALANCE AMOUNT....");
                        } else {
                            balance = balance - amount;
                            System.out.println("AMOUNT WITHDRAWN SUCCESSFULLY...");
                            System.out.println("YOUR NEW BALANCE IS : "+ balance);
                        }
                    } else if (choice==4) {
                        System.out.println("THANKYOU FOR USING BANK OF BARODA ATM.....");
                        System.out.println("COME BACK AGAIN");
                    } else {
                        System.out.println("INVALID CHOICE..");
                    }
                } while (choice!=4);

            }else {
                max_attempts++;
                System.out.println("INVALID PIN...");

                int remaining_attempts = 3 - max_attempts;
                System.out.println("YOUR REMAINING ATTEMPTS: "+remaining_attempts);

                if(max_attempts>=3){
                    System.out.println("ATM BLOCKED");
                }
            }
        }
    }
}
