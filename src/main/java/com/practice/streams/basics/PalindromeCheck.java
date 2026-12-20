package com.practice.streams.basics;

import java.util.stream.IntStream;

public class PalindromeCheck {

    public static boolean solution(String s){
//        s=s.toLowerCase();

        return IntStream.range(0,s.length())
                .allMatch(idx -> s.charAt(idx)==s.charAt(s.length()-idx-1));
    }


    public static void main(String[] args) {
        System.out.println(solution("malayalam"));
        System.out.println(solution("madhu"));
    }
}
