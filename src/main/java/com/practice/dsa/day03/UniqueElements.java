package com.practice.dsa.day03;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class UniqueElements {

    public static boolean solution(int []a){
        //Hashing Technique
//        HashMap<Integer,Integer> hashMap = new HashMap<>();
//
//        for(int i:a) hashMap.put(i,hashMap.getOrDefault(i,0)+1);
//
//        for(Map.Entry<Integer,Integer> entry: hashMap.entrySet()){
//            if(entry.getValue()>=2) return true;
//        }
//
//        return false;

        Set<Integer> hashSet = new HashSet<>();

        for(int i:a) {
            if(!hashSet.add(i)) return true;
            hashSet.add(i);
        }
        return false;
    }



    static void main(String[] args) {
        System.out.println(solution(new int[]{1,2,3,1}));
        System.out.println(solution(new int[]{1,2,3,4}));
        System.out.println(solution(new int[]{1,1,1,3,3,4,3,2,4,2}));
    }
}
