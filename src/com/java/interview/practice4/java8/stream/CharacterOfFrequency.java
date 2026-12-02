package com.java.interview.practice4.java8.stream;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CharacterOfFrequency {
    public static void main(String[] args) {

        List<String> stringList = List.of("Anand Kumar", "Rahul Kumar", "Anand Mohan");

        Map<Character, Long> frqOfChar = stringList.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').collect(Collectors.groupingBy(ch -> ch, Collectors.counting()));
        System.out.println(frqOfChar);

    }
}
