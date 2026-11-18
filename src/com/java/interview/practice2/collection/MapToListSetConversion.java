package com.java.interview.practice2.collection;

import java.util.*;

public class MapToListSetConversion {
    public static void main(String[] args) {

        HashMap<Integer, String> mapString = new HashMap<>();
        mapString.put(1, "one");
        mapString.put(2, "two");
        mapString.put(3, "three");
        mapString.put(4, "four");
        mapString.put(5, "five");
        mapString.put(6, "two");

        for (Map.Entry<Integer,String>mapEntry: mapString.entrySet()){
            System.out.println(mapEntry.getKey()+"-> "+mapEntry.getValue());
        }

        //map to list
        System.out.println();
        List<Map.Entry<Integer,String>>mapToList = new ArrayList<>(mapString.entrySet());
        for (Map.Entry map1: mapToList){
            System.out.println(map1.getValue());
        }

        //map to set
        System.out.println();
        HashSet<String> stringHashSet = new HashSet<>(mapString.values());
        Iterator<String> setIterator = stringHashSet.iterator();
        while (setIterator.hasNext()){
            System.out.println(setIterator.next());
        }
    }
}
