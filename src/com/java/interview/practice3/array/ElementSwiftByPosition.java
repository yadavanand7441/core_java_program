package com.java.interview.practice3.array;

public class ElementSwiftByPosition {
    public static void main(String[] args) {
        int[] arr= {1,5,2,4,7,6};

        int first=0,last=arr.length-1;
        while(first>last){
            int temp=arr[first];
            arr[first]=arr[last];
            arr[last]=temp;
            first++;
            last--;

        }
        for (int j=0;j<arr.length;j++){
            System.out.print(arr[j]+" ");
        }

    }
}
