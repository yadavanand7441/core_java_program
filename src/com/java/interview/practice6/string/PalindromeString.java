package com.java.interview.practice6.string;

public class PalindromeString {
    public static void main(String[] args) {

        String str = "abcde";

        int len = str.length();
        boolean flag = true;
        for (int i = 0; i < len / 2; i++) {
            if (str.charAt(i) == str.charAt(len - i - 1)) {
                flag = false;
                break;
            }
        }
        if (flag) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not palindrome");
        }
    }
}
