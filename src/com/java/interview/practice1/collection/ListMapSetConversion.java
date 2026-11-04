package com.java.interview.practice1.collection;

import java.util.*;

public class ListMapSetConversion {
    public static void main(String[] args) {

        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(23);
        list.add(3);
        list.add(4);
        list.add(47);
        list.add(4);

        ListIterator<Integer> listIterator=list.listIterator();
        while(listIterator.hasNext()){
            System.out.print(listIterator.next()+" ");
        }
        System.out.println();
        System.out.println("============================");
        Set<Integer> set=new HashSet<>(list);
        Iterator<Integer> iterator=set.iterator();
        while(iterator.hasNext()){
            System.out.print(iterator.next()+" ");
        }

        System.out.println();
        System.out.println("==========================");
        Map<Integer,Integer> map=new HashMap<>();
        for (int i=0;i<list.size();i++){
            map.put(i,list.get(i));
        }
        for (Map.Entry maps: map.entrySet()){
            System.out.println(maps.getKey()+": "+maps.getValue());
        }
        System.out.println("===================================");



        /**
         from Set to list, map
         */
        Set<String> stringSet=new HashSet<>();
        stringSet.add("Anand");
        stringSet.add("Kumar");
        stringSet.add("Mohan");
        stringSet.add("Sohan");
        stringSet.add("Sohan");
        stringSet.add("Rahul");

        Iterator<String> setIterator = stringSet.iterator();
        while(setIterator.hasNext()){
            System.out.print(setIterator.next()+" ");
        }
        System.out.println();
        System.out.println("============================");
        ArrayList<String> stringList = new ArrayList<>();
        Iterator<String> stringSetIterator = stringSet.iterator();
        while(stringSetIterator.hasNext()){
            stringList.add(stringSetIterator.next());
        }
        System.out.println(stringList);
        System.out.println();
        System.out.println("===============================");

        Map<Integer,String> setToMap=new HashMap<>();
        Iterator<String> its = stringSet.iterator();
        int index=0;
        while(its.hasNext()){
            setToMap.put(index,its.next());
            index++;
        }
        for (Map.Entry maps: setToMap.entrySet()){
            System.out.println(maps.getKey()+": "+maps.getValue());
        }

        /**
         from Map to list, set
         */
        System.out.println("================================");
        Map<Integer,String> mapsData=new HashMap<>();
        mapsData.put(1,"anand");
        mapsData.put(2,"kumar");
        mapsData.put(3,"hello");
        mapsData.put(4,"anand");
        mapsData.put(5,"hi");
        mapsData.put(6,"excellent");

        for (Map.Entry maps:mapsData.entrySet()){
            System.out.println(maps.getKey()+": "+maps.getValue());
        }

        System.out.println();
        System.out.println("===============================");
        List<Map.Entry>mapToList = new ArrayList<>(mapsData.entrySet());
        for (Map.Entry maps1: mapToList){
            System.out.println(maps1.getValue());
        }

        System.out.println();
        System.out.println("===============================");
        Set<String>mapToSet=new HashSet<>(mapsData.values());
        Iterator<String> mapSetiterator = mapToSet.iterator();
        while(mapSetiterator.hasNext()){
            System.out.println(mapSetiterator.next());
        }


    }
}
