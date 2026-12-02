package com.java.interview.practice4.collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

public class MapToListSetConversion {
    public static void main(String[] args) {

        Map<Integer, String> map = Map.of(1, "Anand ", 2, "Kumar", 3, "Yadav");
        System.out.println("original map is : ");
        for (Map.Entry<Integer, String> maps : map.entrySet()) {
            System.out.println(maps.getKey() + " " + maps.getValue());
        }

        /**
         * map to list conversion
         *
         */
        System.out.println("map to lis");
        ArrayList<String> list = new ArrayList<>(map.values());
        System.out.println(list);

        ArrayList<String> list1 = new ArrayList<>();
        for (Map.Entry<Integer, String> listMap : map.entrySet()) {
            list1.add(listMap.getValue());
        }
        System.out.println(list1);

        /**
         * map to set conversion
         *
         */
        System.out.println("set conversion");
        HashSet<String> set = new HashSet<>();
        for (Map.Entry<Integer, String> setMap : map.entrySet()) {
            set.add(setMap.getValue());
        }
        System.out.println(set);
    }
}
