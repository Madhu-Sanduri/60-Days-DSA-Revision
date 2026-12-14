package com.practice.dsa.day08;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InsertInterval {

    public static String solution(int [][]a,int []interval){
        int len=a.length;
        int [][]mergedArr = new int[len+1][2];
        for(int i=0;i<len;i++){
            mergedArr[i][0]=a[i][0];
            mergedArr[i][1]=a[i][1];
        }
        mergedArr[len][0]=interval[0];
        mergedArr[len][1]=interval[1];

        Arrays.sort(mergedArr, (x,y) -> Integer.compare(x[0],y[0]));
        int max=mergedArr[0][1];
        int min=mergedArr[0][0];

        List<int[]> list = new ArrayList<>();

        for(int i=1;i<mergedArr.length;i++){

            if(max>=mergedArr[i][0]){
                min=Math.min(min,mergedArr[i][0]);
                max=Math.max(max,mergedArr[i][1]);
            }
            else{
                list.add(new int[]{min,max});
                min=mergedArr[i][0];
                max=mergedArr[i][1];
            }
        }
        list.add(new int[]{min,max});

        mergedArr=new int[list.size()][2];

        for(int i=0;i<list.size();i++){
            mergedArr[i][0]=list.get(i)[0];
            mergedArr[i][1]=list.get(i)[1];
        }



        return null;
    }


    public static void main(String[] args) {
        System.out.println(solution(new int[][]{{1,2},{3,5},{6,7},{8,10},{12,16}},new int[]{4,8}));
        System.out.println(solution(new int[][]{{1,3},{6,9}},new int[]{2,5}));
    }
}
