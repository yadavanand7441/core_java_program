package com.java.interview.practice4.java8.stream;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class NumberMaxMin {
    public static void main(String[] args) {


        List<Integer> list = List.of(34, 12, 36, 89, 76, 45, 24, 108,12,34,34);
        Integer firstMax = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        System.out.println("firstMax: " + firstMax);

        Integer secondMin = list.stream().sorted().skip(1).findFirst().orElse(null);
        System.out.println("secondMin: " + secondMin);

        HashSet<Integer> set = new HashSet<>();
        List<Integer> duplicateElements = list.stream().filter(e -> !set.add(e)).distinct().collect(Collectors.toList());
        System.out.println("duplicateElements: " + duplicateElements);

    }
}
