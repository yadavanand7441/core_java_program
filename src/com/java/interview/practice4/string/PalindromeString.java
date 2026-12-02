package com.java.interview.practice4.string;

public class PalindromeString {
    public static void main(String[] args) {

        String str ="cabcdef";
        boolean flag =true;

        for (int i = 0; i < str.length()/2; i++) {
            if (str.charAt(i)==str.charAt(str.length()-i-1)) {
                flag=false;
                break;
            }
        }
        if (flag){
            System.out.println("Palindrome");
        }
        else  {
            System.out.println("Not Palindrome");
        }
    }
}
