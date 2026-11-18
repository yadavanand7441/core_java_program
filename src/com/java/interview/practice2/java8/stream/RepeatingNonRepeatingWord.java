package com.java.interview.practice2.java8.stream;

import java.util.ArrayList;
import java.util.Arrays;

public class RepeatingNonRepeatingWord {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>(Arrays.asList("Anand Kumar", "Rahul Kumar", "Anand Mohan"));

        /**
         * Repeating examples start from here
         */
        String firstRepeatingWord = list.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(ch -> list.stream()
                        .flatMap(str -> Arrays.stream(str.split(" "))).filter(c -> c.equals(ch)).count() > 1).skip(0)
                .findFirst().orElse(null);
        System.out.println("first repeating word: " + firstRepeatingWord);

        String secondRepeatingWord = list.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(ch -> list.stream()
                .flatMap(str -> Arrays.stream(str.split(" "))).filter(c -> c.equals(ch))
                .count() > 1).skip(1).findFirst().orElse(null);
        System.out.println("second repeating word: " + secondRepeatingWord);



        /**
         * Non-Repeating word example starts from here
         */
        String firstNonRepeatingWord = list.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(ch -> list.stream()
                        .flatMap(str -> Arrays.stream(str.split(" "))).filter(c -> c.equals(ch)).count() > 1).skip(0)
                .findFirst().orElse(null);
        System.out.println("firstNonRepeatingWord " + firstNonRepeatingWord);

        String secondNonRepeatingWord = list.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(ch -> list.stream()
                .flatMap(str -> Arrays.stream(str.split(" "))).filter(c -> c.equals(ch))
                .count() > 1).skip(1).findFirst().orElse(null);
        System.out.println("secondNonRepeatingWord " + secondNonRepeatingWord);
    }
}
