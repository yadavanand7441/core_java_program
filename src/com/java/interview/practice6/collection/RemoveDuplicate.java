package com.java.interview.practice6.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class RemoveDuplicate {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 2, 6, 1, 7, 8));

        for (int i = 0; i < list.size(); i++) {
            ListIterator<Integer> listIterator = list.listIterator(i + 1);
            while (listIterator.hasNext()) {
                if (list.get(i).equals(listIterator.next())) {
                    listIterator.remove();
                }
            }
        }
        System.out.println(list);
    }
}
