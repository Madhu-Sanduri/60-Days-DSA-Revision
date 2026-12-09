package com.practice.dsa.day04;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ValidPalindrome {

    public static boolean solution(String s){
//        String []strings=s.toLowerCase().trim().split("\\s+");
//        System.out.println(Arrays.toString(strings));
//        String combinedString = Arrays.stream(strings).collect(Collectors.joining(""));
//        System.out.println(combinedString);
//;        int len=combinedString.length();
//
//        int start=0,end=len-1;
//
//        while (start<=end){
//            if(combinedString.charAt(start)!=combinedString.charAt(end)) return false;
//            start++;
//            end--;
//        }
//
//        return true;


        s= s.trim().toLowerCase();
        int start=0,end=s.length()-1;

        while (start<=end){
            char left=s.charAt(start);
            char right =s.charAt(end);

            if((Character.isAlphabetic(left) || Character.isDigit(left)) &&
                    (Character.isAlphabetic(right) || Character.isDigit(right))){

                if(left!=right) return false;
                start++;
                end--;
            }


            else if(!Character.isAlphabetic(left) && !Character.isDigit(left)) start++;
            else end--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(solution("race a car"));
        System.out.println(solution("0P"));
        System.out.println(solution("A man, a plan, a canal: Panama"));
    }
}
