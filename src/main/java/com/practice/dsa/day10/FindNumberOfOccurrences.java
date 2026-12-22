package com.practice.dsa.day10;

public class FindNumberOfOccurrences {

    public static int solution(int []a,int target){
        int first=firstIndex(a,target);
        int last=lastIndex(a,target);

        if(first==-1 || last==-1) return 0;

        return Math.abs(last-first)+1;
    }

    static int firstIndex(int []a,int target){
        int len=a.length;
        int start=0,end=len-1;
        int minIdx=Integer.MAX_VALUE;

        while (start<=end){
            int mid=start+(end-start)/2;
            if(a[mid]==target) minIdx=Math.min(minIdx,mid);
            if(a[mid]<target) start=mid+1;
            else end=mid-1;
        }

        return minIdx==Integer.MAX_VALUE?-1:minIdx;
    }


    static int lastIndex(int []a,int target){
        int len=a.length;
        int start=0,end=len-1;
        int maxIdx=-1;

        while (start<=end){
            int mid=start+(end-start)/2;
            if(a[mid]==target) maxIdx=Math.max(maxIdx,mid);
            if(a[mid]<=target) start=mid+1;
            else end=mid-1;
        }

        return maxIdx;
    }



    public static void main(String[] args) {
        System.out.println(solution(new int[]{1, 1, 2, 2, 2, 2, 3},2));
        System.out.println(solution(new int[]{4, 4, 8, 8, 8, 15, 16, 23, 23, 42},8));
        System.out.println(solution(new int[]{3, 5, 5, 5, 5, 7, 8, 8},6));
    }
}
