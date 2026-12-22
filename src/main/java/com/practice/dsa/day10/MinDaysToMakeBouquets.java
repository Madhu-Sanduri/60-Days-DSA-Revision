package com.practice.dsa.day10;

import java.util.Arrays;

public class MinDaysToMakeBouquets {

    public static int solution(int []bloomDay,int m,int k){

        int len=bloomDay.length;
        int start= Arrays.stream(bloomDay).min().getAsInt();
        int end= Arrays.stream(bloomDay).max().getAsInt();
        int minDays=Integer.MAX_VALUE;

        while (start<=end){
            int mid= start+(end-start)/2;
            int valid=helper(bloomDay,mid,k);
            if(valid>=m){
                minDays=Math.min(minDays,mid);
            }

            if(valid>=m) end=mid-1;
            else start=mid+1;
        }

        return minDays==Integer.MAX_VALUE?-1:minDays;
    }

    static int helper(int []a,int value,int k){
        int count=0;
        int sum=0;

        for(int i:a){
            if(i<=value){
                count++;
            }
            else count=0;

            if(count==k) {
                sum++;
                count=0;
            }
        }

        return sum;
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[]{1000000000,1000000000},1,1));
        System.out.println(solution(new int[]{7,7,7,7,12,7,7},2,3));
        System.out.println(solution(new int[]{1,10,3,10,2},3,1));
        System.out.println(solution(new int[]{1,10,3,10,2},3,2));
    }
}
