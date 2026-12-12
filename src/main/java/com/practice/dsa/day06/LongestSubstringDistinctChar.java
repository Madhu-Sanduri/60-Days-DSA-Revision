package com.practice.dsa.day06;

public class LongestSubstringDistinctChar {

    public static int solution(String s,int k){
        int len=s.length();
        int []map = new int[26];
        int maxLen=Integer.MIN_VALUE;
        int left=0,right=0;
        int distinctCount=0;
        while (right<len){
            char currentChat = s.charAt(right);
            if(map[currentChat-'a']==0){
                distinctCount++;
            }
            map[currentChat-'a']++;

            if(distinctCount<=k) {
                maxLen=Math.max(maxLen,(right-left+1));
            }

            while (distinctCount>k){
//                maxLen=Math.max(maxLen,(right-left+1));
                map[s.charAt(left)-'a']--;
                if (map[s.charAt(left)-'a']==0) distinctCount--;
                left++;
            }

            right++;
        }
        if(distinctCount<=k) {
            maxLen=Math.max(maxLen,(right-left));
        }

        return maxLen;
    }

// You are given a string 'str' and an integer ‘K’. Your task is to find the length of the largest substring with at most ‘K’ distinct characters
    public static void main(String[] args) {
        System.out.println(solution("aaaaaaaa",3)); //8
        System.out.println(solution("abbbbbbc",2)); //7
        System.out.println(solution("abcddefg",3)); //4
    }
}
