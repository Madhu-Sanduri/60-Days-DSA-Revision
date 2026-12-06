package com.practice.dsa.day02;

public class MajorityElementI {

    public static int solution(int []a){
        //Boyer-Moore's Voting Algorithm
        int len=a.length;
        int result=a[0];
        int count=0;

        for(int i=0;i<len;i++){

            if(a[i]==result){
                count++;
            }
            else count--;

            if(count<0){
                result=a[i];
                count=1;
            }
        }
        return result;
    }

    static void main(String[] args) {
        System.out.println(solution(new int[]{3,2,3}));
        System.out.println(solution(new int[]{2,2,1,1,1,2,2}));
    }
}
