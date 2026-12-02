package com.java.interview.practice4.collection;

import java.util.List;
import java.util.ListIterator;

public class PrintDuplicateElements {
    public static void main(String[] args) {

        List<Integer> list = List.of(12, 34, 16, 12, 56, 78, 34, 89,16);

        for (int i = 0; i < list.size(); i++) {
            ListIterator<Integer> listIterator = list.listIterator(i + 1);
            while (listIterator.hasNext()) {
                if (list.get(i).equals(listIterator.next())) {
                    System.out.println(list.get(i));
                    break;
                }
            }
        }
    }
}
