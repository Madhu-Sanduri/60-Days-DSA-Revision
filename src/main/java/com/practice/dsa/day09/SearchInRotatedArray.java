package com.practice.dsa.day09;

public class SearchInRotatedArray {

    public static int solution(int []a,int target){

        int len=a.length;
        int start=0,end=len-1;

        while (start<=end){
            int mid= start+(end-start)/2;
            if(a[mid]==target) return mid;

            if(a[start]<=a[mid]){
                if(a[start]<=target && a[mid]>target) end=mid-1;
                else start=mid+1;
            }
            else if(a[end]>=a[mid]){
                if(a[end]>=target && a[mid]<target) start=mid+1;
                else end=mid-1;
            }
        }

        return -1;
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[]{4,5,6,7,0,1,2},0));
        System.out.println(solution(new int[]{4,5,6,7,0,1,2},3));
        System.out.println(solution(new int[]{1},0)); //-1
    }
}

/*

 => 4,5,6,7,0,1,2
s=0,e=6
mid= 6/2 => 3

if(a[mid]>target)



* */