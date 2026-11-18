package com.java.interview.practice2.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class SecondMaximumElementFromList {
    public static void main(String[] args) {

        ArrayList<Integer> listInteger = new ArrayList<>(Arrays.asList(12, 34, 19, 56, 23, 11));
        Collections.sort(listInteger);
        Integer secondMax = listInteger.get(listInteger.size() - 2);
        System.out.println(secondMax);
    }
}
