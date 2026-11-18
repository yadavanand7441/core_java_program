package com.java.interview.practice2.collection;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class SetToMapListConversion {
    public static void main(String[] args) {

        HashSet<String> stringSet = new HashSet<>();
        stringSet.add("a");
        stringSet.add("b");
        stringSet.add("c");
        stringSet.add("d");

        Iterator<String> setIterator = stringSet.iterator();
        while(setIterator.hasNext()){
            System.out.print(setIterator.next()+" ");
        }

        System.out.println("============================");
        // set to map
        int index = 0;
        HashMap<Integer, String> maps = new HashMap<>();
        Iterator<String> setItr = stringSet.iterator();
        while (setItr.hasNext()){
            maps.put(index,setItr.next());
            index++;
        }
        for (Map.Entry mapString: maps.entrySet()){
            System.out.println(mapString.getKey()+" "+mapString.getValue());
        }
    }
}
