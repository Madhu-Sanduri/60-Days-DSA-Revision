package com.practice.dsa.day09;

public class SquareRoot {

    public static int solution(int x){
        int s=0,e=x;

        while (s<=e){

            int mid=s+(e-s)/2;

            if((long) mid*mid>x) e=mid-1;
            else s=mid+1;
        }
        return e;
    }

    public static void main(String[] args) {
        System.out.println(solution(4));
        System.out.println(solution(8));
        System.out.println(solution(69));
        System.out.println(solution(100));
        System.out.println(solution(1000));
        System.out.println(solution(150));
    }
}
