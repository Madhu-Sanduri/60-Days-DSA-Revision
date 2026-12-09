package com.practice.dsa.day03;

import java.util.*;

public class GroupAnagrams {

    public static List<List<String>> solution(String []s){

        HashMap<String,List<String>> listHashMap = new HashMap<>();

        for(int i=0;i<s.length;i++){
            String sortedString = sortingHelper(s[i]);

            if(!listHashMap.isEmpty() && listHashMap.containsKey(sortedString)){
                listHashMap.get(sortedString).add(s[i]);
            }

            else listHashMap.put(sortedString,new ArrayList<>(List.of(s[i])));
        }

        List<List<String>> lists = new ArrayList<>();

        for(Map.Entry<String,List<String>> listEntry: listHashMap.entrySet()){
            lists.add(listEntry.getValue());
        }

        return lists;
    }

    static String sortingHelper(String s){
        int []map =new int[26];

        for(char c:s.toCharArray()){
            map[c-'a']++;
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<26;i++){
            while (map[i]>0){
                sb.append((char)(i+'a'));
                map[i]--;
            }
        }
        return sb.toString();
    }


    static void main(String[] args) {
        System.out.println(solution(new String[]{"eat","tea","tan","ate","nat","bat"}));
        System.out.println(solution(new String[]{""}));
    }
}
