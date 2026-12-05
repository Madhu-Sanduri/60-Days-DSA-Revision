package com.practice.dsa.day01;

import java.util.Arrays;

public class RunningSumArray {

    public static String solution(int []a){
        int len=a.length;
        int [] sumArray = new int[len];
        sumArray[0]=a[0];
        for(int i=1;i<len;i++){
            sumArray[i]= sumArray[i-1]+a[i];
        }

        return Arrays.toString(sumArray);
    }


    static void main(String[] args) {
        System.out.println(solution(new int[]{1,2,3,4}));
    }
}
