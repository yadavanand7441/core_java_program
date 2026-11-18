package com.java.interview.practice2.string;

public class PalindromeString {
    public static void main(String[] args) {

        String str="abcbas";
        boolean flag =true;
        for (int i=0;i<str.length()/2;i++){
            if (str.charAt(i)!=str.charAt(str.length()-i-1)){
                flag=false;
                break;
            }
        }
        if (flag){
            System.out.println("palindrome");
        }else {
            System.out.println("not palindrome");
        }
    }
}
