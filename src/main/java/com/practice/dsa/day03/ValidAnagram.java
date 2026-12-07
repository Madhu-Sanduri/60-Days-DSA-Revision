package com.practice.dsa.day03;

public class ValidAnagram {

    public static boolean solution(String s1,String s2){


        s1=s1.toLowerCase().trim();
        s2=s2.toLowerCase().trim();

        if(s1.length()!=s2.length()) return false;

        int []map = new int[26];
        for(int i=0;i<s1.length();i++){
            map[s1.charAt(i)-'a']++;
            map[s2.charAt(i)-'a']--;
        }

        for(int i:map){
            if(i!=0) return false;
        }

        return true;
    }


    static void main(String[] args) {
        System.out.println(solution("listen","SilEnt"));
        System.out.println(solution("anagram","nagarAM"));
        System.out.println(solution("DesKtOP","laptop"));
    }
}
