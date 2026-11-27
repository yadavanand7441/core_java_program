package com.java.interview.practice3.java8.stream;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class NumberMaxMin {
    public static void main(String[] args) {

        List<Integer> integerList = List.of(12, 45, 23, 16, 78, 36,12,23);
        Integer firstMax = integerList.stream().sorted(Comparator.reverseOrder()).skip(0).findFirst().orElse(null);
        System.out.println("firstMax: " + firstMax);

        Integer secondMax = integerList.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        System.out.println("secondMax: " + secondMax);

        Integer firstMin = integerList.stream().sorted().skip(0).findFirst().orElse(null);
        System.out.println("firstMin: " + firstMin);

        HashSet<Integer> set = new HashSet<>();
        List<Integer> duplicatePrintFromList = integerList.stream().sorted().filter(e -> !set.add(e)).distinct().collect(Collectors.toList());
        System.out.println("duplicatePrintFromList: " + duplicatePrintFromList);
    }
}
