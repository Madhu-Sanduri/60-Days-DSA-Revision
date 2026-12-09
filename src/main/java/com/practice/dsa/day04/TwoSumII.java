package com.practice.dsa.day04;

public class TwoSumII {

    public static int[] solution(int []a,int target){
        int len = a.length;
        int start=0;int end=len-1;

        while (start<=end){
            int sum=a[start]+a[end];
            if(sum==target) return new int[]{start+1,end+1};
            if(sum<target) start++;
            else end--;
        }

        return new int[]{};
    }

    static void main(String[] args) {
        System.out.println(solution(new int[]{2,7,11,15},9));
        System.out.println(solution(new int[]{2,3,4},6));
        System.out.println(solution(new int[]{-1,0},-1));
    }
}
