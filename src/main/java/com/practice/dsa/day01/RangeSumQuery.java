package com.practice.dsa.day01;

public class RangeSumQuery {

    int [] prefixSum;

    public RangeSumQuery(int[] a) {
        int len = a.length;
        prefixSum = new int[len];
        prefixSum[0]=a[0];

        for(int i=1;i<len;i++){
            prefixSum[i] = prefixSum[i-1]+a[i];
        }
    }

    public int sumRange(int left, int right) {
        if(left==0) return prefixSum[right];

        return prefixSum[right]-prefixSum[left-1];
    }
}
