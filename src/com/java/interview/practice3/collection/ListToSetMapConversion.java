package com.java.interview.practice3.collection;

import java.util.*;

public class ListToSetMapConversion {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(12, 34, 23, 56, 16,23));
        System.out.println("Original list: "+list);

        /**
         * List to set Conversion
         */
        HashSet<Integer> set = new HashSet<>(list);
        System.out.print("set with iterator: ");
        Iterator<Integer> iterator = set.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next()+" ");
        }
        System.out.println();
        System.out.println("set: "+set);

        /**
         * List to Map conversion
         */
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i=0;i<list.size();i++){
            map.put(list.get(i),i);
        }
        for (Map.Entry mapData: map.entrySet()){
            System.out.println(mapData.getKey()+" "+mapData.getValue());
        }

    }
}
