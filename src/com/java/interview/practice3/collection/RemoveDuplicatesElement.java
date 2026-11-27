package com.java.interview.practice3.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;

public class RemoveDuplicatesElement {
    public static void main(String[] args) {

        ArrayList<Integer> listInteger = new ArrayList<>(Arrays.asList(12, 5, 3, 6, 3, 7, 6, 89, 67));

        for (int i=0;i<listInteger.size();i++){
            ListIterator<Integer> listIterator = listInteger.listIterator(i + 1);
            while (listIterator.hasNext()){
                if (listInteger.get(i).equals(listIterator.next())){
                    listIterator.remove();
                }
            }
        }
        for (int i=0;i<listInteger.size();i++){
            System.out.print(listInteger.get(i)+" ");
        }
    }
}
