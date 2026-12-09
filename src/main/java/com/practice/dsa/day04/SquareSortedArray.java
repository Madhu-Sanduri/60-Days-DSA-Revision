package com.practice.dsa.day04;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SquareSortedArray {

    public static String solution(int []a){

        int []map = new int[10001];

        for(int i:a){
            map[Math.abs(i)]++;
        }

        int idx=0;

        for(int i=0;i<map.length;i++){
            int count=map[i];
            while (count>0){
                a[idx++]=i*i;
                count--;
            }
        }

        return Arrays.toString(a);
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[]{-4,-1,0,3,10}));
        System.out.println(solution(new int[]{-7,-3,2,3,11}));
    }
}
