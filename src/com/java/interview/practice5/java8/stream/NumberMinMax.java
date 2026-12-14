package com.java.interview.practice5.java8.stream;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class NumberMinMax {
    public static void main(String[] args) {

        List<Integer> list = List.of(34, 12, 36, 89, 76, 45, 24, 108,12,34,34);

        Integer firstMax = list.stream().sorted(Comparator.reverseOrder()).skip(0).findFirst().orElse(null);
        System.out.println("firstMax:" + firstMax);

        Integer secondMax = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        System.out.println("secondMax:" + secondMax);

        Integer firstMin = list.stream().sorted().findFirst().orElse(null);
        System.out.println("firstMin:" + firstMin);

        HashSet<Integer> set = new HashSet<>();
        List<Integer> duplicateElements = list.stream().filter(e -> !set.add(e)).distinct().collect(Collectors.toList());
        System.out.println("duplicateElements: " + duplicateElements);
    }
}
