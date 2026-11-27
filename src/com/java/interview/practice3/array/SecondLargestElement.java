package com.java.interview.practice3.array;

public class SecondLargestElement {

    public static int secondLargest(int a[], int total){
        int temp;
        for (int i=0;i<a.length;i++){
            for (int j=i+1;j<a.length;j++){
                if (a[i]>a[j]){
                    temp =a[i];
                    a[i]=a[j];
                    a[j] =temp;
                }
            }
        }
        return a[total-2];
    }
    public static void main(String[] args) {

        int[] arr ={2,4,1,6,7,3,9};
        int len =arr.length;
        System.out.println("secondLargest elements: "+secondLargest(arr,len));
    }
}
