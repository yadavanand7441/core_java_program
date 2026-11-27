package com.java.interview.practice3.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;

public class PrintDuplicateElements {
    public static void main(String[] args) {

        ArrayList<Integer> listInteger = new ArrayList<>(Arrays.asList(12, 4, 3, 23, 4, 6, 3, 8,12));
        for (int i=0;i<listInteger.size();i++){
            ListIterator<Integer> listIterator = listInteger.listIterator(i + 1);
            while(listIterator.hasNext()){
                if (listInteger.get(i).equals(listIterator.next())){
                    System.out.println(listInteger.get(i));
                    break;
                }

            }
        }
    }
}
