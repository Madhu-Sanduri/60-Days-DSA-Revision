package com.practice.dsa.day01;

import java.util.Arrays;

public class FindPivotIndex {

    public static int solution(int []a){
        int sumOfArray = Arrays.stream(a).sum();

        int leftSum=0;
        int len=a.length;

        for(int i=0;i<len;i++){
            if(leftSum==sumOfArray-a[i]-leftSum) return i;
            leftSum+=a[i];
        }

        return -1;
    }

    static void main(String[] args) {
        System.out.println(solution(new int[]{1,7,3,6,5,6}));
        System.out.println(solution(new int[]{1,2,3}));
        System.out.println(solution(new int[]{2,1,-1}));
    }
}
