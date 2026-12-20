package com.practice.dsa.day09;

import java.util.Arrays;

public class FindFirstAndLastPosition {

    public static String solution(int[] a, int target) {
        // TODO: implement binary search for first and last index
        int min=firstPosition(a,target);
        int max=lastPosition(a,target);

        if(min==-1 || max==-1) return Arrays.toString(new int[]{-1, -1});
        return Arrays.toString(new int[]{min,max});
    }

    static int firstPosition(int []a,int target){
        int len=a.length;
        int minIdx=Integer.MAX_VALUE;
        int start=0,end=len-1;

        while (start<=end){
            int mid=start+(end-start)/2;
            if(a[mid]==target) minIdx=Math.min(minIdx,mid);

            if(a[mid]<target) start=mid+1;
            else end=mid-1;
        }
        return minIdx==Integer.MAX_VALUE?-1:minIdx;
    }


    static int lastPosition(int []a,int target){
        int len=a.length;
        int maxIdx=-1;
        int start=0,end=len-1;

        while (start<=end){
            int mid=start+(end-start)/2;
            if(a[mid]==target) maxIdx=Math.max(maxIdx,mid);
            if(a[mid]<=target) start=mid+1;
            else end=mid-1;
        }

        return maxIdx;
    }

    public static void main(String[] args) {
        // 1. Target appears multiple times in the middle -> Expected: [3, 4]
        System.out.println(solution(new int[]{5, 7, 7, 8, 8, 10}, 8));

        // 2. Target does not exist in array -> Expected: [-1, -1]
        System.out.println(solution(new int[]{5, 7, 7, 8, 8, 10}, 6));

        // 3. Empty array -> Expected: [-1, -1]
        System.out.println(solution(new int[]{}, 0));

        // 4. Single element matching target -> Expected: [0, 0]
        System.out.println(solution(new int[]{1}, 1));

        // 5. Single element not matching target -> Expected: [-1, -1]
        System.out.println(solution(new int[]{1}, 0));

        // 6. All elements equal to target -> Expected: [0, 4]
        System.out.println(solution(new int[]{2, 2, 2, 2, 2}, 2));

        // 7. Target appears only once (middle) -> Expected: [2, 2]
        System.out.println(solution(new int[]{1, 3, 5, 7, 9}, 5));

        // 8. Target appears at the very start -> Expected: [0, 1]
        System.out.println(solution(new int[]{2, 2, 4, 6, 8}, 2));

        // 9. Target appears at the very end -> Expected: [3, 5]
        System.out.println(solution(new int[]{1, 3, 5, 9, 9, 9}, 9));

        // 10. Negative numbers -> Expected: [1, 3]
        System.out.println(solution(new int[]{-10, -3, -3, -3, 0, 4}, -3));

        // 11. Target smaller than minimum element -> Expected: [-1, -1]
        System.out.println(solution(new int[]{2, 4, 6, 8}, 1));

        // 12. Target larger than maximum element -> Expected: [-1, -1]
        System.out.println(solution(new int[]{2, 4, 6, 8}, 10));
    }
}