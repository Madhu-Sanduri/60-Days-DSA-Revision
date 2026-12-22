package com.practice.dsa.day10;

import java.util.Arrays;

public class KokoEatingBananas {

    public static int solution(int []piles,int hours){
        int len=piles.length;
        int start= 1;
        int end=Arrays.stream(piles).max().getAsInt();
        int minHours=Integer.MAX_VALUE;

        while (start<=end){
            int mid=start+(end-start)/2;
            int isValid=helper(piles,mid);

            if(isValid<=hours){
                minHours=Math.min(minHours,mid);
            }

            if(isValid<=hours) end=mid-1;
            else start=mid+1;
        }

        return minHours;
    }

    static int helper(int []a,int hour){
        int numberOfHours=0;

        for(int i:a){
            numberOfHours= (numberOfHours+ (int) Math.ceil((double) i /hour));
        }

        return numberOfHours;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[]{805306368,805306368,805306368},1000000000));
        System.out.println(solution(new int[]{312884470},312884469));
        System.out.println(solution(new int[]{3,6,7,11},8));
        System.out.println(solution(new int[]{30,11,23,4,20},5));
    }
}
