package com.java.interview.practice2.string;

public class RemoveDuplicateCharacter {
    public static void main(String[] args) {

        String str="Anand Kumar";
        str=str.toLowerCase();
        char[] arr=str.toCharArray();
        int[] frq =new int[arr.length];

        for (int i=0;i<arr.length;i++){
            frq[i]=1;
            for (int j=i+1;j<arr.length;j++){
                if (arr[i]==arr[j]){
                    frq[i]++;
                    arr[j]='0';
                }
            }
        }
        System.out.println("String after removing duplicate character");
        for (int i=0;i<frq.length;i++){
            if (arr[i]!=' ' && arr[i]!='0' && frq[i]==1){
                System.out.println(arr[i]);
            }
        }
    }
}
