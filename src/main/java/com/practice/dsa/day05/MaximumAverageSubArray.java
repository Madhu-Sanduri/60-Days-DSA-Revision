package com.practice.dsa.day05;

public class MaximumAverageSubArray {

    public static double solution(int []a,int k){
        int len=a.length;
        int sum=0;
        double maxAverage=-100000;

        for(int i=0;i<k;i++){
            sum+=a[i];
        }
        maxAverage=Math.max(maxAverage,(double)sum/k);

        for(int i=k;i<len;i++){
            sum+=a[i]-a[i-k];
            maxAverage=Math.max(maxAverage,(double)sum/k);
        }

        return maxAverage;
    }



    static void main(String[] args) {
        System.out.println(solution(new int[]{1,12,-5,-6,50,3},4));
        System.out.println(solution(new int[]{-1},1));
    }
}
