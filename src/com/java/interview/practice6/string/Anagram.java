package com.java.interview.practice6.string;

import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {

        String s1 = "Brag";
        String s2 = "Grab";

        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        char[] str1 = s1.toCharArray();
        char[] str2 = s2.toCharArray();
        Arrays.sort(str1);
        Arrays.sort(str2);
        if (Arrays.equals(str1, str2) == true) {
            System.out.println("Anagram string");
        } else {
            System.out.println("Not Anagram string");
        }
    }
}
