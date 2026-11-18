package com.java.interview.practice2.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;

public class RemoveDuplicatesElements {
    public static void main(String[] args) {

        ArrayList<Integer> integerList = new ArrayList<>(Arrays.asList(12, 3, 6, 3, 7, 8, 9, 7, 4));
        for (int i=0;i<integerList.size();i++){
            ListIterator<Integer> listIterator = integerList.listIterator(i + 1);
            while(listIterator.hasNext()){
                if (integerList.get(i).equals(listIterator.next())){
                    listIterator.remove();
                }
            }
        }
        System.out.println("list after duplicate removed: "+integerList);
    }
}
