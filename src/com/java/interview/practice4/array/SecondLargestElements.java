package com.java.interview.practice4.array;

public class SecondLargestElements {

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
    public static void main(String[] args) {

        int[] arr ={1,2,3,4,8,6};
        int len =arr.length;
        System.out.println("second largest elements of array is : "+secondLargestElements(arr,len));
    }
}
