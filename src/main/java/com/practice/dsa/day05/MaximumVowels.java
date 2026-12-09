package com.practice.dsa.day05;

public class MaximumVowels {

    public static int solution(String s,int k){
        String vowels = "aeiou";
        int []map = new int[26];
        for(char c:vowels.toCharArray()){
            map[c-'a']++;
        }

        int count=0;
        int maxVowel=Integer.MIN_VALUE;

        for(int i=0;i<k;i++){
            count+= map[s.charAt(i)-'a'];
        }

        maxVowel=Math.max(count,maxVowel);

        for(int i=k;i<s.length();i++){
            count=count+ map[s.charAt(i)-'a']-map[s.charAt(i-k)-'a'];
            maxVowel=Math.max(maxVowel,count);
        }
        return maxVowel;
    }


    static void main(String[] args) {
        System.out.println(solution("leetcode",3));
        System.out.println(solution("abciiidef",3));
        System.out.println(solution("aeiou",2));
    }
}
