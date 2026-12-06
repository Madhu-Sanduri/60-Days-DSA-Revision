package com.practice.dsa.day02;

import java.util.HashMap;
import java.util.Map;

public class SubarraySumEquals {

    public static int solution(int []a,int k){
        int len=a.length;
        int count=0;
        int prefixSum=0;
        HashMap<Integer,Integer> hashMap = new HashMap<>(Map.of(0,1));
        for(int i=0;i<len;i++){
            prefixSum+=a[i];
            int res = prefixSum-k;
            if(!hashMap.isEmpty() && hashMap.containsKey(res)){
                count+=hashMap.get(res);
            }

            hashMap.put(prefixSum,hashMap.getOrDefault(prefixSum,0)+1);
        }

        return count;

    }

    static void main(String[] args) {
        System.out.println(solution(new int[]{1,2,3},3)); //2
        System.out.println(solution(new int[]{1,1,1},2)); //2
        System.out.println(solution(new int[]{3,4,7,-2,2,1,4,2},7));
    }
}
