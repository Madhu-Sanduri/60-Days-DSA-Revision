package com.practice.dsa.day01;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

    //Brute force solution
//    public static String solution(int []a,int target){
//
//        int len=a.length;
//        for(int i=0;i<len;i++){
//            for(int j=i+1;j<len;j++){
//                if(a[i]+a[j]==target){
//                    int []out = {i,j};
//
//                    return Arrays.toString(out);
//                }
//            }
//        }
//
//        return null;
//    }
    // Optimized Solution
    public static String solution(int []a,int target){
        int len = a.length;
        HashMap<Integer,Integer> hashMap = new HashMap<>();
        for(int i=0;i<len;i++){
            if(!hashMap.isEmpty() && hashMap.containsKey(target-a[i])){
                int []out = {i,hashMap.get(target-a[i])};
                return Arrays.toString(out);
            }
            hashMap.put(a[i],i);
        }

        return null;
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[]{2,7,11,15},9));
        System.out.println(solution(new int[]{3,2,4},6));
    }
}
