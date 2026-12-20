package com.practice.streams.basics;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MaximumRepeatedChar {

    public static Character solution(String s){
        return s.chars()
                .mapToObj(c -> (char)c)
                .collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting())
                )
                .entrySet()
                .stream()
                .max(Comparator.comparingLong(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .stream()
                .findFirst()
                .orElse(null);

    }

    public static void main(String[] args) {
        System.out.println(solution("programming"));
        System.out.println(solution("laptop"));
        System.out.println(solution("aaabbbcccc"));
        System.out.println(solution("aaaabbbbcccc"));
        System.out.println(solution(""));
    }
}
