package com.java.interview.practice4.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class RemoveDuplicateElements {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(12, 5, 3, 6, 3, 7, 6, 89, 67));

        for (int i=0;i<list.size();i++){
            ListIterator<Integer> listIterator = list.listIterator(i + 1);
            while (listIterator.hasNext()){
                if (list.get(i).equals(listIterator.next())){
                    listIterator.remove();

                }
            }
        }
        for (int i = 0; i < list.size(); i++){
            System.out.print(list.get(i)+" ");
        }
    }
}
