package com.java.interview.practice6.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

public class MaxAndSecondMax {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 2, 6, 1, 7, 8));

        Collections.sort(list);
        Integer firstMax = list.get(list.size() - 1);
        System.out.println("firstMax: " + firstMax);

        Integer secondMax = list.get(list.size() - 2);
        System.out.println("secondMax: " + secondMax);

         list.parallelStream().forEach(System.out::print);
        System.out.println();
        System.out.println("===========================");
         list.stream().parallel().forEach(System.out::print);

    }
}
