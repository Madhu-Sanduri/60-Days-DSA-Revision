package com.practice.dsa.day04;

public class ContainerWater {

    public static int solution(int []a){
        int len=a.length;
        int start=0,end=len-1;
        int maxArea=Integer.MIN_VALUE;
        while (start<end){
            int area= Math.min(a[start],a[end])*(end-start);
            maxArea=Math.max(maxArea,area);
            if(a[start]<a[end]) start++;
            else end--;
        }

        return maxArea;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[]{1,8,6,2,5,4,8,3,7}));
        System.out.println(solution(new int[]{1,1}));
    }
}
