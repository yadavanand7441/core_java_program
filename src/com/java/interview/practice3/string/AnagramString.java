package com.java.interview.practice3.string;

import java.util.Arrays;

public class AnagramString {
    public static void main(String[] args) {

        String str1 = "grab";
        String str2 = "brag";
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if (Arrays.equals(arr1, arr2) == true) {
            System.out.println("Anagram String");
        } else {
            System.out.println("Not Anagram String");
        }
    }
}
