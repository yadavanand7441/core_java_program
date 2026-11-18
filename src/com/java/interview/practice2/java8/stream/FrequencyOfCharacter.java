package com.java.interview.practice2.java8.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyOfCharacter {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>(Arrays.asList("Anand Kumar", "Rahul Kumar", "Anand Mohan"));

        Map<Character, Long> frqOfCharacter = list.stream().flatMap(str -> str.toLowerCase().chars()
                        .mapToObj(c -> (char) c)).filter(ch -> ch != ' ')
                .collect(Collectors.groupingBy(ch -> ch, Collectors.counting()));
        System.out.println(frqOfCharacter);
    }
}
