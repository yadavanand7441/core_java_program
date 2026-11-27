package com.java.interview.practice3.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SecondMaximumElements {
    public static void main(String[] args) {

        List<Integer> integers = new ArrayList<>(Arrays.asList(12, 45, 23, 56, 34, 67, 46, 89));

        Collections.sort(integers);
        System.out.println("original list after sorting: "+integers);
        Integer secondMax = integers.get(integers.size() - 2);
        System.out.println("Second max: "+secondMax);

        /**
         * First maximum elements from list
         */
        Integer firstMax = integers.get(integers.size() - 1);
        System.out.println("First Max: "+firstMax);

    }
}
