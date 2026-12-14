package com.practice.dsa.day08;

import java.util.Arrays;

public class MinBallons {

    public static int solution(int [][]a){

        int len=a.length;
        int ballons=1;
        Arrays.sort(a,(x,y) -> Integer.compare(x[1],y[1]));

        int max=a[0][1];

        for(int i=1;i<len;i++){
            if(max<a[i][0]){
                ballons++;
                max=Math.max(max,a[i][1]);
            }
        }

        return ballons;
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[][] {{3,9},{7,12},{3,8},{6,8},{9,10},{2,9},{0,9},{3,9},{0,6},{2,8}}));
        System.out.println(solution(new int[][] {{10,16},{2,8},{1,6},{7,12}}));
        System.out.println(solution(new int[][] {{1,2},{3,4},{5,6},{7,8}}));
        System.out.println(solution(new int[][] {{1,2},{2,3},{3,4},{4,5}}));
    }
}
