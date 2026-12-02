package com.java.interview.practice4.string;

public class SwapTwoString {
    public static void main(String[] args) {
        String str1 ="Developer";
        String str2 ="Java";

        str1 = str1+str2;
        str2=str1.substring(0,str1.length()-str2.length());
        str1 = str1.substring(str2.length());
        System.out.println("string after swap: "+str1+" "+str2);
    }
}
