package com.java.interview.practice6.string;

public class SwapTwoString {
    public static void main(String[] args) {
        String str1 ="Developer";
        String str2 ="Java";

        str1 = str1+str2;
        str2 = str1.substring(0,str1.length()-str2.length());
        System.out.println("str2: "+str2);
        str1 = str1.substring(str2.length());
        System.out.println("str1: "+str1);
        System.out.println("Final string: "+str1+" "+str2);
    }
}
