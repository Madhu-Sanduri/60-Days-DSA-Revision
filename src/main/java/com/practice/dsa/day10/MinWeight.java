package com.practice.dsa.day10;

import java.util.Arrays;

public class MinWeight {

    public static int solution(int []w,int days){

        int start= Arrays.stream(w).max().getAsInt();
        int end = Arrays.stream(w).sum();
        int minWeight=Integer.MAX_VALUE;

        while (start<=end){
            int mid= start+(end-start)/2;
            int helperValue=helper(w,mid);
            if(helperValue<=days){
                minWeight=Math.min(minWeight,mid);
            }

            if(helperValue<=days){
                end=mid-1;
            }
            else start=mid+1;

        }
        return minWeight;
    }

    static int helper(int []w,int k){
        int sum=0;
        int numberOfDay=1;

        for(int i:w){
            if(sum+i<=k) sum+=i;
            else {
                numberOfDay++;
                sum=i;
            }
        }

        return numberOfDay;
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[]{1,2,3,1,1},4));
        System.out.println(solution(new int[]{1,2,3,4,5,6,7,8,9,10},5));
        System.out.println(solution(new int[]{3,2,2,4,1,4},3));
    }
}
