package org.example;

public class TwoSum {
    public static void main(String[] args){
        int[]arr={10,20,30,40,50,60};
        int left=0;
        int right= arr.length-1;
        int target=200;
        boolean flag=false;

        while(left<right){
            int sum=arr[left]+arr[right];
            if(sum==target){
                System.out.println("Pair found"+arr[left]+" "+arr[right]);
                flag=true;
            }
            left++;
            right--;
        }
        if(!flag){
            System.out.println("NO Pair found..");
        }


    }

}
