package com.practice.streams.basics;

import java.util.Arrays;
import java.util.Comparator;

public class MaximumLength {

    public static String solution(String []s){
        return Arrays.stream(s)
                .max(Comparator.comparing(String::length))
                .orElse(null);

    }

    public static void main(String[] args) {
        System.out.println(solution(new String[]{"aaa","vfre","laptop","desktop"}));
    }
}
