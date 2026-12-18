package com.java.interview.practice6.collection;

import java.util.*;

public class ListToSetMapConversion {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 2, 6, 1, 7, 8));
        System.out.print("original list:");
        ListIterator<Integer> listIterator = list.listIterator();
        while (listIterator.hasNext()){
            System.out.print(listIterator.next()+" ");
        }

        System.out.println();

        System.out.print("list to set: ");
        HashSet<Integer> set = new HashSet<>(list);
        Iterator<Integer> iterator = set.iterator();
        while (iterator.hasNext()){
            System.out.print(iterator.next()+" ");
        }
        System.out.println();

        System.out.println("list to map: ");

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i=0;i<list.size();i++){
            map.put(i,list.get(i));
        }
        for (Map.Entry<Integer,Integer>maps: map.entrySet()){
            System.out.println(maps.getKey()+" "+maps.getValue());
        }
    }
}
