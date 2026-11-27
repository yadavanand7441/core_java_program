package com.java.interview.practice3.collection;

import java.util.*;

public class MapToListSet {
    public static void main(String[] args) {

        Map<Integer,String> map =new HashMap<>();
        map.put(1,"a");
        map.put(2,"b");
        map.put(3,"c");
        map.put(4,"d");
        map.put(5,"c");

        System.out.println("Original map"+map);

        /**
         * map to List conversion
         *
         */
        // first approach
        ArrayList<String> list = new ArrayList<>(map.values());
        System.out.println("list"+list);

        // 2nd approach
        List<String> list1 =new ArrayList<>();
        for (Map.Entry<Integer,String> map1: map.entrySet()){
            list1.add(map1.getValue());
        }
        for (int i=0;i<list1.size();i++){
            System.out.print(list1.get(i)+" ");
        }
        System.out.println();

        /**
         * map tp set conversion
         *
         */
        System.out.println("set");
        HashSet<String> set = new HashSet<>();
        for (Map.Entry<Integer,String> mapData: map.entrySet()){
            set.add(mapData.getValue());
        }
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()){
            System.out.print(iterator.next()+" ");
        }
    }
}
