package org.example;

public class Pattern2 {
    public static void main(String[] args){
        for(int i=0;i<5;i++){
            // space
            for(int j=5;j>i;j--){
                System.out.print(" ");
            }
            //star

            for(int k=0;k<i+1;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
