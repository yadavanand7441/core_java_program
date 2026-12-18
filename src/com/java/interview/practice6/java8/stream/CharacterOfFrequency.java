package com.java.interview.practice6.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CharacterOfFrequency {
    public static void main(String[] args) {

        List<String> list = Arrays.asList("Anand Kumar", "Rahul Kumar", "Anand Mohan");

        /**
         *  find character of frequency in a list of string
         */

        Map<Character, Long> frqOfCharacter = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').collect(Collectors.groupingBy(ch -> ch, Collectors.counting()));
        System.out.println(frqOfCharacter);
    }
}
