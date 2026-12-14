package com.java.interview.practice5.array;

import java.util.Arrays;

public class RemoveAllDuplicates {
    public static void main(String[] args) {

        int[] a ={1,2,5,3,2,6,4,3,7,8,9};
        boolean[] isVisited = new boolean[a.length];
        Arrays.sort(a);
        for (int i=0;i<a.length-1;i++){
            if (a[i]==a[i+1]){
                isVisited[i]=true;
                isVisited[i+1]=true;
            }
        }
        for (int i=0;i<a.length;i++){
            if (!isVisited[i]){
                System.out.println(a[i]+" ");
            }
        }
    }
}
