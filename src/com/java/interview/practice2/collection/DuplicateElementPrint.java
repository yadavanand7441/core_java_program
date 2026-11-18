package com.java.interview.practice2.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class DuplicateElementPrint {
    public static void main(String[] args) {

        List<Integer> listInteger = new ArrayList<>(Arrays.asList(12, 4, 6, 12, 67, 34, 27, 6, 7, 3, 4,67,4));

        for (int i=0;i<listInteger.size();i++){
            ListIterator<Integer> listIterator = listInteger.listIterator(i+1);
            while (listIterator.hasNext()){
                if (listInteger.get(i).equals(listIterator.next())){
                    System.out.println(listInteger.get(i));
                    break;
                }
            }
        }
    }
}
