package com.practice.dsa.day01;

public class MaximumSubArray {

    public static int solution(int []a){
        int len=a.length;
        int maxSum=Integer.MIN_VALUE;
        int sum=a[0];

        for(int i=1;i<len;i++){
            maxSum=Math.max(maxSum,sum);
            sum=Math.max(a[i],sum+a[i]);
        }
        return Math.max(sum,maxSum);
    }


    static void main(String[] args) {
        System.out.println(solution(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
        System.out.println(solution(new int[]{1}));
        System.out.println(solution(new int[]{5,4,-1,7,8}));
    }
}
