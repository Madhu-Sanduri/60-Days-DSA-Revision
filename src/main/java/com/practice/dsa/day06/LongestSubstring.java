package com.practice.dsa.day06;

import java.util.ArrayList;
import java.util.List;

public class LongestSubstring {

   /* public static int solution(String s){
        if(s.isBlank()) return 0;
        int len = s.length();
        int left=0,right=0;
        int []map = new int[256];
        int max=Integer.MIN_VALUE;
        while (right<len){
            if(map[s.charAt(right)]==0){
                map[s.charAt(right)]++;
                right++;
            }
            else{
                max=Math.max(max,(right-left));
                while (map[s.charAt(right)]>0){
                    map[s.charAt(left)]--;
                    left++;
                }
            }
        }
        max=Math.max(max,(right-left));

        return max;
    }
*/


    public static int solution(String s){
        int len=s.length();
        List<Character> list = new ArrayList<>();
        int max=Integer.MIN_VALUE;
        for(int i=0;i<len;i++){
            char currentChat = s.charAt(i);
            if(list.contains(currentChat)){
                int lastIdx = list.lastIndexOf(currentChat);
                max=Math.max(max,list.size());
                list.subList(0,lastIdx+1).clear();
            }
            list.add(currentChat);
        }
        max=Math.max(max,list.size());
        return max;
    }

    static void main(String[] args) {
        System.out.println(solution("dvdf"));
        System.out.println(solution(" "));
        System.out.println(solution("tmmzuxt"));
        System.out.println(solution("abcabcbb"));
        System.out.println(solution("bbbbb"));
        System.out.println(solution("pwwkew"));
    }
}
