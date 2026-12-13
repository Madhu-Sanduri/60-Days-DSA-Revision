package com.practice.dsa.day08;

import java.util.Arrays;

public class BubbleSort {

    public static String solution(int []arr){
        int len=arr.length;

        for(int i=0;i<len;i++){
            for(int j=0;j<len-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }

        return Arrays.toString(arr);
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[]{4,5,0,1,-2,3,7}));
        System.out.println(solution(new int[]{1,2,3,4,5,6,7}));
        System.out.println(solution(new int[]{7,6,5,4,3,2,1}));
    }
}
