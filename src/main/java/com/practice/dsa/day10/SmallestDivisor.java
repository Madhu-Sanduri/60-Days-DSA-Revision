package com.practice.dsa.day10;

import java.util.Arrays;

public class SmallestDivisor {

    public static int solution(int []a,int threshold){
        int len=a.length;
        int start=0,end= Arrays.stream(a).max().getAsInt();
        int minValue=Integer.MAX_VALUE;

        while (start<=end){
            int mid=start+(end-start)/2;
            int helperValue=helper(a,mid);

            if(helperValue<=threshold){
                minValue=Math.min(minValue,mid);
            }

            if(helperValue<=threshold) end=mid-1;
            else start=mid+1;
        }
        return minValue==Integer.MIN_VALUE?0:minValue;
    }

    static int helper(int []a,int divisor){
        int sum=0;
        for(int i:a){
            sum = (int) (sum + Math.ceil((double) i / divisor));
        }

        return sum;
    }

    public static void main(String[] args) {

        System.out.println(solution(new int[]{1,2,5,9},6));
        System.out.println(solution(new int[]{44,22,33,11,1},5));
    }
}
