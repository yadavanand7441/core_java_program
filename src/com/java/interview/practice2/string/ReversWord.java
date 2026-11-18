package com.java.interview.practice2.string;

public class ReversWord {
    public static void main(String[] args) {

        String str= "Anand Kumar Yadav";

        String[] split = str.split(" ");
        for (int i= split.length-1;i>=0;i--){
            System.out.print(split[i]+" ");
        }
    }
}
