package com.java.interview.practice4.array;

public class ElementSwiftByPosition {
    public static void main(String[] args) {

        int[] arr ={1,2,3,4,5};
        int left =0,right = arr.length-1;

        while (left>right){
            int temp =arr[left];
            arr[left] =arr[right];
            arr[right] =temp;
            left++;
            right--;
        }
        System.out.println("array after swift by thier position: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
