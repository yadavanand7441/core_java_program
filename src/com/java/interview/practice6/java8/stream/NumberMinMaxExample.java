package com.java.interview.practice6.java8.stream;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class NumberMinMaxExample {
    public static void main(String[] args) {

        List<Integer> list = List.of(34, 12, 36, 89, 76, 45, 24, 108,12,34,34);
        Integer firstMax = list.stream().sorted(Comparator.reverseOrder()).skip(0).findFirst().orElse(null);
        System.out.println("First max: " + firstMax);

        Integer firstMin = list.stream().sorted().findFirst().orElse(null);
        System.out.println("First min: " + firstMin);

        Set<Integer> set =new HashSet<>();
        List<Integer> duplicatePrint = list.stream().filter(e -> !set.add(e)).distinct().collect(Collectors.toList());
        System.out.println("Duplicate print: " + duplicatePrint);
    }
}
