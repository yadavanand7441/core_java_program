package com.java.interview.practice6.string;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {

        String str = "anand kumar";

        char[] arr = str.toCharArray();

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == ' ') {
                continue;
            }
            boolean isRepeated = false;
            for (int j = 0; j < arr.length; j++) {
                if (i != j && arr[i] == arr[j]) {
                    isRepeated = true;
                    break;
                }
            }
            if (!isRepeated) {
                count++;
            }
            if (count == 2) {
                System.out.println("2nd NonRepeated character: "+arr[i]);
            }

        }
    }
}
