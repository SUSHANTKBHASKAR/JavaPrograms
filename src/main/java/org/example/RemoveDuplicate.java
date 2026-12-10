package org.example;

public class RemoveDuplicate {
    public static void main(String[] args){
        int arr[]={0,0,1,1,2,2,3,3};
        int i=0;
        int j= arr.length-1;
        for( i=0;i<arr.length-1;i++){
            if(arr[i]!=arr[j]){
                arr[i]=arr[j];
                i++;
            }
            System.out.println(arr[i]);
        }
    }

}
