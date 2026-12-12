package com.practice.dsa.day06;

public class MinimumSizeSubArraySum {

    public static int solution(int target, int[] a){
        int len=a.length;
        int left=0,right=0;
        int sum=0;
        int minLen=Integer.MAX_VALUE;

        while (right<len){
            sum+=a[right];
            if(sum>=target){
                while (sum>=target){
                    minLen=Math.min(minLen,right-left+1);
                    sum-=a[left];
                    left++;
                }
            }

            right++;
        }

        return minLen==Integer.MAX_VALUE?0:minLen;
    }


    public static void main(String[] args) {
        System.out.println(solution(7, new int[]{2,3,1,2,4,3}));
        System.out.println(solution(15, new int[]{1,2,3,4,5}));
        System.out.println(solution(4, new int[]{1,4,4}));
        System.out.println(solution(11, new int[]{1,1,1,1,1,1,1,1}));
    }
}
