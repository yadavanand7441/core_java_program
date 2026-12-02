package com.java.interview.practice4.collection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class SetToListMap {
    public static void main(String[] args) {

        Set<Integer> set = Set.of(12, 23, 45, 56, 24);
        System.out.println("original set: " + set);

        /**
         * set to list
         *
         */
        ArrayList<Integer> list = new ArrayList<>(set);
        System.out.println("new list: " + list);


        /**
         * set to map
         *
         */
        int index = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        Iterator<Integer> setItr = set.iterator();
        while (setItr.hasNext()) {
            map.put(index,setItr.next());
            index++;
        }
        System.out.println("new map: " + map);
    }
}
