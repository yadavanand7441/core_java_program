package com.java.interview.practice2.collection;

import java.util.*;

public class ListToSetMapConversion {
    public static void main(String[] args) {

        ArrayList<Integer> listInteger = new ArrayList<>();
        listInteger.add(12);
        listInteger.add(34);
        listInteger.add(19);
        listInteger.add(56);
        listInteger.add(23);
        listInteger.add(21);
        listInteger.add(23);
        listInteger.add(21);
        listInteger.add(16);
        listInteger.add(19);

        System.out.println("Original List: ");
        Iterator<Integer>integerIterator = listInteger.iterator();
        while (integerIterator.hasNext()){
            System.out.print(integerIterator.next()+" ");
        }

        // list to set
        System.out.println();
        System.out.println("list after converted into set");
        Set<Integer>setInteger = new HashSet<>();
        setInteger.addAll(listInteger);
        Iterator<Integer> setIterator = setInteger.iterator();
        while (setIterator.hasNext()){
            System.out.print(setIterator.next()+" ");
        }

        // list to map
        System.out.println();
        System.out.println("list after converted into map");
        HashMap<Integer, Integer> mapInteger = new HashMap<>();
        for (int i=0;i<listInteger.size();i++){
            mapInteger.put(i,listInteger.get(i));
        }
        for (Map.Entry<Integer,Integer>mapInt: mapInteger.entrySet()){
            System.out.println(mapInt.getKey()+" "+mapInt.getValue());
        }
    }
}
