package com.practice.dsa.day02;

import java.util.Arrays;

public class RotateArrayK {

    public static String solution(int []arr,int k){
        int len= arr.length;
         k=k%len;
         reverseHelper(arr,0,len-1);
         reverseHelper(arr,0,k-1);
         reverseHelper(arr,k,len-1);

         return Arrays.toString(arr);
    }

    static void reverseHelper(int []arr,int start,int end){
        while (start<=end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }


    static void main(String[] args) {
        System.out.println(solution(new int[]{1,2,3,4,5,6,7},3));
        System.out.println(solution(new int[]{1,2,3,4,5,6,7},5));
        System.out.println(solution(new int[]{1,2,3,4,5,6,7},17));
        System.out.println(solution(new int[]{-1,-100,3,99},2));
    }
}
