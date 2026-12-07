package com.practice.dsa.day03;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstUniqueCharacter {
    public static int solution(String s){

        //Efficient Hashing..

        int []map = new int[26];

        for(int c:s.toCharArray()){
            map[c-'a']++;
        }

        int idx=0;
        for(int c:s.toCharArray()){
            if(map[c-'a']==1) return idx;
            idx++;
        }

        return -1;


//        Map<Character,Integer> hashing = new LinkedHashMap<>();
//
//        for(char c:s.toCharArray()){
//            hashing.put(c,hashing.getOrDefault(c,0)+1);
//        }
//
//        for(Map.Entry<Character,Integer> entry:hashing.entrySet()){
//            if(entry.getValue()==1) return s.indexOf(entry.getKey());
//        }
//
//        return -1;

        //Streams.

//        Character char1= s.chars()
//                .mapToObj(c -> (char)c)
//                .collect(Collectors.groupingBy(Function.identity(),
//                        LinkedHashMap::new,
//                        Collectors.counting()))
//                .entrySet()
//                .stream()
//                .filter(entry -> entry.getValue()==1)
//                .map(Map.Entry::getKey)
//                .findFirst()
//                .orElse(null);
//
//        if(char1==null) return -1;
//
//        return s.indexOf(char1);
    }


    static void main(String[] args) {
        System.out.println(solution("google"));
        System.out.println(solution("laptop"));
        System.out.println(solution("leetcode"));
        System.out.println(solution("loveleetcode"));
        System.out.println(solution("aaabbbb"));
    }
}
