package com.java.interview.practice6.array;

import java.util.Scanner;

public class ElementSwiftByPosition {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter teh size of array");
        int size = sc.nextInt();
        int[] a = new int[size];
        System.out.println("enter the elements of array: ");
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }

        int first =0,last=a.length-1;
        while (first>last){
            int temp = a[first];
            a[first] = a[last];
            a[last] = temp;
            first++;
            last--;
        }
        System.out.println("array after swift by position");
        for (int i=0;i<a.length;i++){
            System.out.println(a[i]+" ");
        }
    }
}
