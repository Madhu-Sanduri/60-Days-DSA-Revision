package com.practice.dsa.day04;

import java.util.Arrays;

public class MoveZeros {

    public static String solution(int []a){
//        int idx=0;
//        for(int i:a){
//            if(i!=0) a[idx++]=i;
//        }
//
//        for(int i=idx;i<a.length;i++){
//            a[i]=0;
//        }

        int left=0;
        int len=a.length;
        for(int i=0;i<len;i++){
            if(a[i]!=0){
                int temp = a[i];
                a[i]=a[left];
                a[left]=temp;
                left++;
            }
        }

        return Arrays.toString(a);
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[]{0,1,0,3,12}));
        System.out.println(solution(new int[]{0,0,0,1,2,3,4,5}));
        System.out.println(solution(new int[]{1,2,3,4,5,0,0,0}));
    }
}
