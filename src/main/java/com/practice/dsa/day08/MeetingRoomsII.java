package com.practice.dsa.day08;

import java.util.Arrays;

public class MeetingRoomsII {

    public static int solution(int []start,int []end){
//        int count=1;
//        int min=end[0];
//        int len=start.length;
//
//        for(int i=1;i<len;i++){
//            if(min>start[i]){
//                count++;
//                min=end[i];
//            }
//        }
//
//        return count;
        if(start==null || end==null || start.length==0 ) return -1;
        int len=start.length;

        Arrays.sort(start);
        Arrays.sort(end);

        int i=0,j=0;
        int room=0,maxRoom=0;

        while (i<len){

            if(start[i]<end[j]){
                room++;
                maxRoom=Math.max(maxRoom,room);
                i++;
            }
            else{
                room--;
                j++;
            }
        }
        return maxRoom;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[]{1, 10, 7} ,new int[]{4, 15, 10}));
        //[1,7,10] => [4,10,15]
        System.out.println(solution(new int[]{2, 9, 6},new int[] {4, 12, 10}));
    }
}
