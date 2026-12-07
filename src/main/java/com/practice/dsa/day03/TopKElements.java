package com.practice.dsa.day03;

import java.util.*;

public class TopKElements {

    public static String solution(int []a,int k){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i:a) map.put(i,map.getOrDefault(i,0)+1);

        PriorityQueue<int []> priorityQueue = new PriorityQueue<>((x,y) -> Integer.compare(y[1],x[1]));

        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            priorityQueue.offer(new int[]{entry.getKey(),entry.getValue()});
        }
        List<Integer> list = new ArrayList<>();

        while (k>0 && !priorityQueue.isEmpty()){
            list.add(priorityQueue.poll()[0]);
            k--;
        }
        int []out = new int[list.size()];
        for(int i=0;i<list.size();i++){
            out[i]=list.get(i);
        }

        return Arrays.toString(out);
    }

    static void main(String[] args) {
        System.out.println(solution(new int[]{1,1,1,2,2,3},2));
        System.out.println(solution(new int[]{1},1));
        System.out.println(solution(new int[]{1,2,1,2,1,2,3,1,3,2},2));
    }
}
