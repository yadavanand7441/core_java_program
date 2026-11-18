package com.java.interview.practice2.string;

public class SwapTwoString {
    public static void main(String[] args) {

        String str1="anand",str2="yadav";
        str1=str1+str2;


        System.out.println(str1);

        str2=str1.substring(0,str1.length()-str2.length());

        System.out.println(str2);

        str1=str1.substring(str2.length());
        System.out.println("after swapping: "+str1+" "+str2);
    }
}
