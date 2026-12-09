package com.practice.dsa.day05;

public class NumberOfSubArrayGreaterThanThreshold {

    public static int solution(int []a,int k,int threshold){
        int count=0;
        int sum=0;
        int len=a.length;

        for(int i=0;i<k;i++){
            sum+=a[i];
        }
        if(sum/k>=threshold) count++;

        for(int i=k;i<len;i++){
            sum+=a[i]-a[i-k];
            if(sum/k>=threshold) count++;

        }

        return count;
    }


    static void main(String[] args) {
        System.out.println(solution(new int[]{2,2,2,2,5,5,5,8},3,4));
        System.out.println(solution(new int[]{11,13,17,23,29,31,7,5,2,3},3,5));
    }
}
