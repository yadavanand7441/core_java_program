package com.java.interview.practice3.string;

public class FirstRepeatingCharacter {
    public static void main(String[] args) {

        String str = "anand kumar";
        char[] arr = str.toCharArray();
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == ' ') {
                continue;
            }
            boolean isRepeating = true;
            for (int j = 0; j < arr.length; j++) {
                if (i != j && arr[i] == arr[j]) {
                    isRepeating = false;
                    break;
                }
            }
            if (!isRepeating) {
                count++;
            }
            if (count == 1) {
                System.out.println(arr[i]);
            }
        }
    }
}
