package org.example;
import java.util.Scanner;
public class Calculator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int num1,num2,result;
        char op;
        System.out.println("Enter The operator for the calculation");
        System.out.println("1. + (Addition)");
        System.out.println("2. - (Subtraction)");
        System.out.println("3. * (Multiplication)");
        System.out.println("4. / (Division)");
        System.out.println("Enter Your Operator: ");
        op = scanner.next().charAt(0);
        switch (op){
            case '+':
                System.out.println("----Addition------");
                System.out.println("Enter the First Number: ");
                num1 = scanner.nextInt();
                System.out.println("Enter the Second Number: ");
                num2 = scanner.nextInt();
                result = num1 + num2;
                System.out.println("Result of "+ num1+ " + " + num2 + " = " + result);
            break;

            case '-':
                System.out.println("----Subtraction------");
                System.out.println("Enter the First Number: ");
                num1 = scanner.nextInt();
                System.out.println("Enter the Second Number: ");
                num2 = scanner.nextInt();
                result = num1 - num2;
                System.out.println("Result of "+ num1+ " - " + num2 + " = " + result);
            break;

            case '*':
                System.out.println("----Multiplication------");
                System.out.println("Enter the First Number: ");
                num1 = scanner.nextInt();
                System.out.println("Enter the Second Number: ");
                num2 = scanner.nextInt();
                result = num1 * num2;
                System.out.println("Result of "+ num1+ " * " + num2 + " = " + result);
            break;

            case '/':

                System.out.println("----Division------");
                System.out.println("Enter the First Number: ");
                num1 = scanner.nextInt();
                System.out.println("Enter the Second Number: ");
                num2 = scanner.nextInt();

                try {
                    result = num1 / num2;
                    System.out.println("Result of "+ num1+ " / " + num2 + " = " + result);
                }catch (ArithmeticException e){
                    System.out.println("Cannot divide by zero");
                }
                break;
            default:
                System.out.println("OOps... You have Entered Invalid Input");
        }

    }
}
