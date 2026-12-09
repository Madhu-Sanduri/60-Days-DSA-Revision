package com.practice.dsa.day05;

public class MaximumSumSubArray {

    public static int solution(int []a,int k){
        int len=a.length;
        int maxSum=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=a[i];
        }
        maxSum=Math.max(maxSum,sum);
        for(int i=k;i<len;i++){
            sum+=a[i]-a[i-k];
            maxSum=Math.max(maxSum,sum);
        }

        return maxSum;
    }


    static void main(String[] args) {
        System.out.println(solution(new int[]{2, 1, 5, 1, 3, 2},3));
        System.out.println(solution(new int[]{2, 1, 5, 1, 3, 2,10,12},3));
    }
}
