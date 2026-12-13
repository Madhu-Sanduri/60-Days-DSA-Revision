package com.practice.dsa.day08;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class MergeIntervals {

    public static String solution(int [][]a){
        int len=a.length;
        int min=a[0][0];
        int max=a[0][1];

        Arrays.sort(a,(x,y) -> Integer.compare(x[1],y[1]));
        List<int []> list = new ArrayList<>();
        for(int i=1;i<len;i++){
            if(max>=a[i][0]){
                min=Math.min(min,a[i][0]);
                max=Math.max(max,a[i][1]);
            }
            else{
                list.add(new int[]{min,max});
                min=a[i][0];
                max=a[i][1];
            }
        }
        list.add(new int[]{min,max});

        for(int []i:list) System.out.println(Arrays.toString(i));

        return null;
    }



    public static void main(String[] args) {
        System.out.println(solution(new int[][] {{1,3},{2,6},{8,10},{15,18}}));
        System.out.println(solution(new int[][]  {{1,4},{4,5}}));
        System.out.println(solution(new int[][]  {{4,7},{1,4}}));
    }
}
