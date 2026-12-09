package com.practice.dsa.day04;

import java.util.Arrays;

public class RemoveDuplicates {

    public static String solution(int []a){
        int len = a.length;
        int slowPointer=0;
        int fastPointer=1;
        int idx=0;

        while (fastPointer<len){
            if(a[slowPointer]!=a[fastPointer]){
                a[idx++]=a[slowPointer];
                slowPointer=fastPointer;
            }
            fastPointer++;

        }
        a[idx]=a[slowPointer];
        return Arrays.toString(a);
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[]{0,0,1,1,1,2,2,3,3,4}));
        System.out.println(solution(new int[]{1,1,2}));
    }
}
