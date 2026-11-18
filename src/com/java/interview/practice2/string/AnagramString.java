package com.java.interview.practice2.string;

import java.util.Arrays;

public class AnagramString {
    public static void main(String[] args) {

        String str1="Brag";
        String str2="Grab";

        str1=str1.toLowerCase();
        str2=str2.toLowerCase();

        if (str1.length()!=str2.length()){
            System.out.println("Strings are not equal");
        }
        else {
            char[] str1CharArray = str1.toCharArray();
            char[] str2CharArray = str2.toCharArray();
            Arrays.sort(str1CharArray);
            Arrays.sort(str2CharArray);

            if (Arrays.equals(str1CharArray,str2CharArray)==true){
                System.out.println("anagram");
            }
            else  {
                System.out.println("not anagram");
            }
        }
    }
}
