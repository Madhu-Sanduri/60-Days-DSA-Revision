package com.practice.dsa.day08;

import java.util.Arrays;

public class SelectionSort {

    public static String solution(int []a){
        int len=a.length;

        for(int i=0;i<len;i++){
            int minIdx=i;
            for(int j=i+1;j<len;j++){
                if(a[j]<a[minIdx]){
                    minIdx=j;
                }
            }

            int temp=a[minIdx];
            a[minIdx]=a[i];
            a[i]=temp;
        }

        return Arrays.toString(a);
    }


    static void main(String[] args) {
        System.out.println(solution(new int[]{4,5,0,1,-2,3,7}));
        System.out.println(solution(new int[]{1,2,3,4,5,6,7}));
        System.out.println(solution(new int[]{7,6,5,4,3,2,1}));
    }
}
