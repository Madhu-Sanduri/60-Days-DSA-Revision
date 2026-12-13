package com.practice.dsa.day08;

import java.util.Arrays;

public class InsertionSort {

    public static String solution(int []a){

        int len=a.length;

        for(int i=1;i<len;i++){
            int key=a[i];
            int j=i-1;

            while (j>=0 && a[j]>key){
                a[j+1]=a[j];
                j--;
            }
            a[j+1]=key;
        }

        return Arrays.toString(a);
    }


    static void main(String[] args) {
        System.out.println(solution(new int[]{4,5,0,1,-2,3,7}));
        System.out.println(solution(new int[]{1,2,3,4,5,6,7}));
        System.out.println(solution(new int[]{7,6,5,4,3,2,1}));
    }
}
