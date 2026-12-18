package com.java.interview.practice6.array;

import java.util.Scanner;

public class SecondLargestElements {

    public static int secondLargest(int a[] , int total){
        int temp;
        for (int i=0; i<total; i++){
            for (int j=i+1; j<total; j++){
                if (a[i]>a[j]){
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        return a[total-2];
    }
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of an array:");
        int arraySize = scanner.nextInt();
        System.out.println("Enter the elements of an array:");
        int[] array = new int[arraySize];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        System.out.println("secondLargest elements: "+secondLargest(array,arraySize));
    }
}
