package com.java.interview.practice4.array;

import java.util.Arrays;

public class RemoveAllDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {12,34,12,56,45,34,78,67,89,57,108,32};

        boolean[] visited = new boolean[arr.length];
        Arrays.sort(arr);
        System.out.println("Original Array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i]==arr[i+1]){
                visited[i]=true;
                visited[i+1]=true;
            }
        }
        System.out.println("Removed all duplicate elements from array");
        for (int i = 0; i < arr.length; i++) {
            if (!visited[i]){
                System.out.print(arr[i]+" ");
            }
        }
        System.out.println();
        int len =arr.length;
        System.out.println("second largest elements of array is : "+secondLargestElements(arr,len));
    }
    public static int secondLargestElements(int a[], int total){
        int temp;
        for (int i = 0; i<a.length; i++){
            for (int j = i+1; j<a.length; j++){
                if (a[i]>a[j]){
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        return a[total-2];
    }
}
