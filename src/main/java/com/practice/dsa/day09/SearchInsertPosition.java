package com.practice.dsa.day09;

public class SearchInsertPosition {
    public static int solution(int []a,int target){
        int len=a.length;
        int start=0,end=len-1;

        if(a[len-1]<target) return len;

        while (start<end){
            int mid = start+(end-start)/2;
            if(a[mid]==target) return mid;

            if(a[mid]<target) start=mid+1;
            else end=mid;
        }
        return start;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[]{1,3,5,6},5));
        System.out.println(solution(new int[]{1,3,5,6},2));
        System.out.println(solution(new int[]{1,3,5,6},7));
    }
}
