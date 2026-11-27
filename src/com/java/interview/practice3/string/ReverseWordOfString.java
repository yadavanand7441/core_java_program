package com.java.interview.practice3.string;

public class ReverseWordOfString {
    public static void main(String[] args) {

        String str= "Anand Kumar Yadav";
        String[] splitWord = str.split(" ");
        for (int i= splitWord.length-1;i>=0;i--){
            System.out.println(splitWord[i]);
        }
    }
}
