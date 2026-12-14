package com.java.interview.practice5.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class SecondMaxElements {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 2, 6, 1, 7, 8));

        Collections.sort(list);
        Integer secondMax = list.get(list.size() - 2);
        System.out.println(secondMax);
    }
}
