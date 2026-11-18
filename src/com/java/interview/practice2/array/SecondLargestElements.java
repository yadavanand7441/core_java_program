package com.java.interview.practice2.array;

import java.util.Scanner;

public class SecondLargestElements {

    public static int secondLargest(int a[], int size){
        int temp;
        for(int i=0;i<a.length;i++){
            for (int j=i+1;j<a.length;j++){
                if(a[i]>a[j]){
                    temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
        return a[size-2];
    }
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int len = sc.nextInt();
        int[] a = new int[len];
        System.out.println("Enter the elements of array");
        for (int i=0;i<len;i++){
            a[i] =sc.nextInt();
        }

        System.out.println("second largest elements: "+secondLargest(a,len));
    }
}
