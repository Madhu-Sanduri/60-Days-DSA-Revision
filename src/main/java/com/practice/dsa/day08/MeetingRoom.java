package com.practice.dsa.day08;

import java.util.Arrays;

public class MeetingRoom {

    public static boolean solution(int [][]a){
        int len=a.length;
        int count=1;
        Arrays.sort(a,(x,y) -> Integer.compare(x[1],y[1]));
        int left=a[0][1];

        for(int i=1;i<len;i++){
            if(left<=a[i][0]){
                count++;
                left=a[i][1];
            }
            else return false;
        }
        return count==len;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[][]{{2, 4}, {9, 12}, {6, 10}}));
        System.out.println(solution(new int[][]{{1, 4}, {10, 15}, {7, 10}}));
    }
}
