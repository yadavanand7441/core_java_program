package com.java.interview.practice2.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class MaximumElementFromList {
    public static void main(String[] args) {

        ArrayList<Integer> listInteger = new ArrayList<>(Arrays.asList(12, 56, 34, 7, 78, 45, 23));
        Collections.sort(listInteger);
        Integer firstMax = listInteger.get(listInteger.size() - 1);
        System.out.println(firstMax);
    }
}
