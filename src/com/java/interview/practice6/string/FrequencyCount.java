package com.java.interview.practice6.string;

public class FrequencyCount {
    public static void main(String[] args) {
        String str = "anand kumar";

        char[] arr = str.toCharArray();
        int[] freq = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            freq[i] = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    freq[i]++;
                    arr[j] = '0';
                }
            }
        }
        for (int i = 0; i < freq.length; i++) {
            if (arr[i] != ' ' && arr[i] != '0') {
                System.out.println(arr[i] + " " + freq[i]);
            }
        }
    }
}
