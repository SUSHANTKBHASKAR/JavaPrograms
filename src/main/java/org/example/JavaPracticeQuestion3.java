package org.example;

import javax.sound.midi.SysexMessage;
import java.util.Scanner;

public class JavaPracticeQuestion3 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int principal;
        float rate;
        int time;

        float simple_Interest;

        System.out.println("Enter The Principal Amount: ");
        principal= sc.nextInt();

        System.out.println("Enter the Rate: ");
        rate= sc.nextFloat();

        System.out.println("Enter the Time: ");
        time= sc.nextInt();

        simple_Interest=(principal*rate*time)/100;

        System.out.println("Simple Interest is: "+simple_Interest);


    }
}
