package com.java.interview.practice5.collection;

import java.util.*;

public class MapToListSetConversion {
    public static void main(String[] args) {

        Map<Integer, String> map = Map.of(1, "Anand", 2, "Kumar", 3, "Yadav",4,"Kumar");
        System.out.println("original map: ");
        for (Map.Entry<Integer, String> entry : map.entrySet()){
            System.out.println(entry.getKey()+" : "+entry.getValue()+" ");
        }
        System.out.println();

        System.out.println("map to list: ");
        ArrayList<String> list = new ArrayList<>();
        for (Map.Entry<Integer, String> entry : map.entrySet()){
            list.add(entry.getValue());
        }
        ListIterator<String> listedIterator = list.listIterator();
        while (listedIterator.hasNext()){
            System.out.println(listedIterator.next()+" ");
        }

        System.out.println("map to set: ");
        HashSet<String> set = new HashSet<>();
        for (Map.Entry<Integer, String> entry : map.entrySet()){
            set.add(entry.getValue());
        }
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()){
            System.out.println(iterator.next()+" ");
        }
    }
}
