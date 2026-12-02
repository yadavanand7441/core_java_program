package com.java.interview.practice4.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class SecondMaximumElements {
    public static void main(String[] args) {

        ArrayList<Integer> listInteger = new ArrayList<>(Arrays.asList(12, 5, 3, 6, 3, 7, 6, 89, 67));

        Collections.sort(listInteger);
        Integer secondMax = listInteger.get(listInteger.size() - 2);
        System.out.println(secondMax);
    }
}
