package com.java.interview.practice3.collection;

import java.util.*;

public class SetToListMapConversion {
    public static void main(String[] args) {

        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(5);

        System.out.println("original set: "+set);

        /**
         * Set to List conversion
         *
         */
        List<Integer> setToList = new ArrayList<>();
        //setToList.addAll(set);
        Iterator<Integer> setIterator = set.iterator();
        while (setIterator.hasNext()){
            setToList.add(setIterator.next());
        }
        System.out.println("setToList: "+setToList);


        /**
         * set to map conversion
         *
         */

        HashMap<Integer, Integer> map = new HashMap<>();
        int index=0;
        Iterator<Integer> setIteratorMap =set.iterator();
        while (setIteratorMap.hasNext()){
            map.put(setIteratorMap.next(),index);
            index++;
        }
        for (Map.Entry mapData: map.entrySet()){
            System.out.println(mapData.getValue()+" "+mapData.getKey());
        }
    }
}
