package com.java.interview.practice2.java8.stream;

import java.util.*;
import java.util.stream.Collectors;

public class NumberHighestLowest {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(Arrays.asList(23,11,57,34,78,4,78,89));

        Integer firstMax = list.stream().sorted(Comparator.reverseOrder()).skip(0).findFirst().orElse(null);
        System.out.println("first max number: " + firstMax);

        Integer secondMax = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        System.out.println("second max number: " + secondMax);

        Integer firstMin = list.stream().sorted().skip(0).findFirst().orElse(null);
        System.out.println("first min number: " + firstMin);

        Set<Integer>set = new HashSet<>();
        List<Integer> integerList = list.stream().sorted().filter(e -> !set.add(e)).distinct().collect(Collectors.toList());
        System.out.println("integerList: " + integerList);
    }
}
