package com.practice.dsa.day08;

import java.util.Arrays;

public class NonOverlappingIntervals {

    public static int solution(int [][]a){

        int len=a.length;
        int count=0;
        Arrays.sort(a,(x,y) -> Integer.compare(x[1],y[1]));
        int max=a[0][1];

        for(int i=1;i<len;i++){
            if(max>a[i][0]){
                count++;
            }
            else{
                max=a[i][1];
            }
        }
        return count;
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[][] { {0,3}, {1,2}, {2,4}, {5,7}, {8,10} }));
        System.out.println(solution(new int[][]{{1,2},{2,3},{3,4},{1,3}}));
        System.out.println(solution(new int[][] {{1,2},{1,2},{1,2}}));
        System.out.println(solution(new int[][]{{1,2},{2,3}}));
    }
}
