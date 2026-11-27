package com.java.interview.practice3.string;

public class PalindromeString {
    public static void main(String[] args) {

        String str = "abcde";
        boolean flag = true;
        int len = str.length() / 2;
        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == str.charAt(str.length() - i - 1)) {
                flag = false;
            }
        }
        if (flag) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
