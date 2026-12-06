package com.practice.dsa.day02;

import java.util.Arrays;

public class ProductOfArrayExceptSelf {

    public static String solution(int []arr){
        int len=arr.length;
//        int [] prefixSum= new int[len];
        int  prefixSum= arr[0];
        int [] suffixSum= new int[len];


        suffixSum[len-1]=arr[len-1];
        for(int i=1;i<len;i++){
            suffixSum[len-i-1] = suffixSum[len-i]*arr[len-i-1];
        }

//        System.out.println(Arrays.toString(prefixSum));
        System.out.println(Arrays.toString(suffixSum));

        int []out = new int[len];

        out[0] = suffixSum[1];

        for(int i=1;i<len-1;i++){
            out[i]= prefixSum*suffixSum[i+1];
            prefixSum*=arr[i];
        }
        out[len-1]=prefixSum;


        return Arrays.toString(out);

    }


    static void main(String[] args) {
        System.out.println(solution(new int[]{1,2,3,4})); //[24,12,8,6]
        System.out.println(solution(new int[]{1,2,3,4,5,6}));
        System.out.println(solution(new int[]{1,2,3,4,5}));
        System.out.println(solution(new int[]{-1,1,0,-3,3}));
        System.out.println(solution(new int[]{-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1}));
    }
}
