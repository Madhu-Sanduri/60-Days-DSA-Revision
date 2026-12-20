package com.practice.dsa.day09;

public class BinarySearch {

    public static int solution(int []a,int target){
        int len=a.length;
        boolean asc = a[0]<a[len-1];
        int start=0,end=len-1;

        while (start<=end){
            int mid = start+(end-start)/2;
            if(target==a[mid]) return mid;
            if(asc){
                if(a[mid]<target) start=mid+1;
                else end=mid-1;
            }
            else{
                if(a[mid]<target) end=mid-1;
                else start=mid+1;
            }
        }

        return -1;
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[]{1,2,3,4,5,6,7,8,9,10},7));
        System.out.println(solution(new int[]{1,2,3,4,5,6,7,8,9,10},9));
        System.out.println(solution(new int[]{1,2,3,4,5,6,7,8,9,10},2));
        System.out.println(solution(new int[]{-7,-4,-2,-1,0,1,4,6,8,10},-4));
        System.out.println(solution(new int[]{-7,-4,-2,-1,0,1,4,6,8,10},0));
        System.out.println(solution(new int[]{10,6,4,3,2,0,-1,-3,-6,-7,-10},-6));
        System.out.println(solution(new int[]{10,6,4,3,2,0,-1,-3,-6,-7,-10},-10));
    }
}
