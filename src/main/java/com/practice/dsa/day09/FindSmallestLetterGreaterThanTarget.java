package com.practice.dsa.day09;

public class FindSmallestLetterGreaterThanTarget {

    public static char solution(char []c,char target){
        int len=c.length;
        int start=0,end=len-1;
        if(c[0]<target && c[len-1]<=target) return c[0];
//        char min=' ';
        while (start<=end){
            int mid = start+(end-start)/2;
            if(c[mid]>target) end=mid-1;
            else start=mid+1;
        }

        return c[start];
    }


    public static void main(String[] args) {
        System.out.println(solution(new char[]{'c','f','j'},'j'));
        System.out.println(solution(new char[]{'c','f','j'},'g'));
        System.out.println(solution(new char[]{'c','f','j'},'a'));
        System.out.println(solution(new char[]{'c','f','j'},'c'));
        System.out.println(solution(new char[]{'x','x','y','y'},'z'));
    }
}
