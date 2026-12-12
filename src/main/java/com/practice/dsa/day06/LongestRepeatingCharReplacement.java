package com.practice.dsa.day06;

public class LongestRepeatingCharReplacement {

    public static int solution(String s,int k){

        int len=s.length();
        int []map = new int[26];
        int maxLen=Integer.MIN_VALUE;
        int maxFreq=Integer.MIN_VALUE;
        int start=0,end=0;

        while (end<len){
            char currentChar = s.charAt(end);
            map[currentChar-'A']++;
            maxFreq=Math.max(maxFreq,map[currentChar-'A']);

            if ((end-start+1)-maxFreq<=k){
                maxLen=Math.max(maxLen,(end-start+1));
            }


            else{
                while ((end-start+1)-maxFreq>k){
                    map[s.charAt(start)-'A']--;
                    start++;
                }
            }

            end++;
        }

        return maxLen;

    }


    public static void main(String[] args) {
        System.out.println(solution("ABAB",2));
        System.out.println(solution("AABABBA",1));
    }
}
