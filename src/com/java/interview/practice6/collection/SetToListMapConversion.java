package com.java.interview.practice6.collection;

import java.util.*;

public class SetToListMapConversion {
    public static void main(String[] args) {

        Set<Integer> set = Set.of(1,2,3,4,5,6,7,8,9,10);

        System.out.print("original set: ");
        Iterator<Integer> iterator = set.iterator();
        while (iterator.hasNext()){
            System.out.print(iterator.next()+" ");
        }
        System.out.println();

        System.out.println("set to  list: ");
        ArrayList<Integer> list = new ArrayList<>(set);
        ListIterator<Integer> listIterator = list.listIterator();
        while (listIterator.hasNext()){
            System.out.print(listIterator.next()+" ");
        }
        System.out.println();

        System.out.println("set to map: ");
        HashMap<Integer, Integer> map = new HashMap<>();
        int index=0;
        Iterator<Integer> iterator1 = set.iterator();
        while (iterator1.hasNext()){
            map.put(index,iterator1.next());
            index++;
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey()+" "+entry.getValue());
        }
    }
}
