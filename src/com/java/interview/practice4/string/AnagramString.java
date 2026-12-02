package com.java.interview.practice4.string;

import java.util.Arrays;

public class AnagramString {
    public static void main(String[] args) {

        String str1 ="Grab";
        String str2 ="Brag";

        str1 = str1.toLowerCase();
        str2 =str2.toLowerCase();

        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        if (arr1.length != arr2.length) {
            System.out.println("Arrays are not equal");
        }
        else {
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            if (Arrays.equals(arr1, arr2)==true) {
                System.out.println("Anagram String");
            }
            else {
                System.out.println("Not Anagram String");
            }
        }
    }
}
