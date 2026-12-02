package com.java.interview.practice4.collection;

import java.util.*;

public class ListToSetMapConversion {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(12, 23, 54, 43, 31, 21, 16));

        System.out.println("original list");
        ListIterator<Integer> listListIterator = list.listIterator();
        while (listListIterator.hasNext()) {
            System.out.print(listListIterator.next()+" ");
        }
        System.out.println();


        /**
         * List to set conversion
         *
         */
        System.out.println("list to set conversion");
        HashSet<Integer> set = new HashSet<>(list);
        Iterator<Integer> setIterator = set.iterator();
        while (setIterator.hasNext()) {
            System.out.print(setIterator.next()+" ");
        }
        System.out.println();

        /**
         * list to map conversion
         *
         */
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            map.put(i, list.get(i));
        }

        for (Map.Entry<Integer,Integer> listToMap: map.entrySet()) {
            System.out.println(listToMap.getKey()+":"+listToMap.getValue());
        }
    }
}
