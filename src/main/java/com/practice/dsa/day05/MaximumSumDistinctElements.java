package com.practice.dsa.day05;

import java.util.HashMap;

public class MaximumSumDistinctElements {

    public static long solution(int []a,int k){
        int len=a.length;
        int []map = new int[10001];
        long sum=0;
        int distinctCount=0;
        long max=Integer.MIN_VALUE;

        for(int i=0;i<k;i++){
            if(map[a[i]]==0) distinctCount++;
            sum+=a[i];
            map[a[i]]++;
        }
        if(distinctCount==k) max=Math.max(max,sum);
        for(int i=k;i<len;i++){
            sum+=a[i]-a[i-k];
            map[a[i-k]]--;
            if(map[a[i-k]]==0) distinctCount--;
            if(map[a[i]]==0) distinctCount++;
            map[a[i]]++;

            if(distinctCount==k) max=Math.max(max,sum);
        }

        return max==Integer.MIN_VALUE?0:max;
    }


    static void main(String[] args) {
        System.out.println(solution(new int[]{9,9,9,6,5,4},3));
        System.out.println(solution(new int[]{1,5,4,2,9,9,9},3));
        System.out.println(solution(new int[]{4,4,4},3));
    }
}
