package com.java.interview.practice6.string;

public class ReverseWordOfString {
    public static void main(String[] args) {

        String s = "Anand Kumar Yadav";

        String[] strArray = s.split(" ");
        for (int i = strArray.length - 1; i >= 0; i--) {
            System.out.println(strArray[i]);
        }

    }
}
