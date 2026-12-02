package com.java.interview.practice4.string;

public class FrequencyCount {
    public static void main(String[] args) {

        String str="anand kumar";
        int[] frq = new int[str.length()];
        char[] arr = str.toCharArray();

        for (int i = 0; i < arr.length; i++) {
            frq[i] =1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    frq[i]++;
                    arr[j] ='0';
                }
            }
        }
        for (int i = 0; i < frq.length; i++) {
            if (arr[i]!=' ' && arr[i]!='0')
                System.out.println(arr[i]+" "+frq[i]);
        }
    }
}
