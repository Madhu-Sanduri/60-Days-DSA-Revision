package com.practice.dsa.day07;

import java.util.*;
import java.util.stream.Collectors;

public class GroupAnagrams {

    public static List<List<String>> solution(String []s){
//        Map<String,List<String>> listMap = Arrays.stream(s)
//                .collect(Collectors.groupingBy( word ->{
//                    char []c=word.toCharArray();
//                    Arrays.sort(c);
//                    return new String(c);
//                }));
//
//        List<List<String>> lists = new ArrayList<>();
//
//        for(Map.Entry<String,List<String>> entry:listMap.entrySet()){
//            lists.add(entry.getValue());
//        }
//
//        return lists;
        Map<String,List<String>> listMap = new HashMap<>();
        for(String i:s){
            char []c = i.toCharArray();
            Arrays.sort(c);
            String sortedString = new String(c);

            if(listMap.containsKey(sortedString)){
                listMap.get(sortedString).add(i);
            }

            else listMap.put(sortedString,new ArrayList<>(List.of(i)));
        }
        List<List<String>> lists = new ArrayList<>();
        for (Map.Entry<String,List<String>> entry: listMap.entrySet()){
            lists.add(entry.getValue());
        }

        return lists;
    }


    static void main(String[] args) {
        System.out.println(solution(new String[]{"eat","tea","tan","ate","nat","bat"}));
        System.out.println(solution(new String[]{" "}));
    }
}
