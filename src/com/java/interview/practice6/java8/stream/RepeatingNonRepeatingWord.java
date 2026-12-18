package com.java.interview.practice6.java8.stream;

import java.util.Arrays;
import java.util.List;

public class RepeatingNonRepeatingWord {
    public static void main(String[] args) {

        List<String> list = Arrays.asList("Anand Kumar", "Rahul Kumar", "Anand Mohan");

        /**
         * first repeating word
         */
        String firstRepeatWord = list.stream().flatMap(str -> Arrays.stream(str.split(" ")))
                .filter(ch -> list.stream().flatMap(str -> Arrays.stream(str.split(" ")))
                        .filter(c -> c.equals(ch)).count() > 1).skip(0).findFirst().orElse(null);
        System.out.println("First repeat word: " + firstRepeatWord);

        /**
         * first second repeating word
         */
        String secondRepeatWord = list.stream().flatMap(str -> Arrays.stream(str.split(" ")))
                .filter(ch -> list.stream().flatMap(str -> Arrays.stream(str.split(" ")))
                        .filter(c -> c.equals(ch)).count() > 1).skip(1).findFirst().orElse(null);
        System.out.println("second repeat word: " + secondRepeatWord);

        /**
         * first non-repeating word
         */
        String firstNonRepeatWord = list.stream().flatMap(str -> Arrays.stream(str.split(" ")))
                .filter(ch -> list.stream().flatMap(str -> Arrays.stream(str.split(" ")))
                        .filter(c -> c.equals(ch)).count() == 1).skip(0).findFirst().orElse(null);
        System.out.println("First non-repeat word: " + firstNonRepeatWord);

        /**
         * first repeating word
         */
        String secondNonRepeatWord = list.stream().flatMap(str -> Arrays.stream(str.split(" ")))
                .filter(ch -> list.stream().flatMap(str -> Arrays.stream(str.split(" ")))
                        .filter(c -> c.equals(ch)).count() == 1).skip(1).findFirst().orElse(null);
        System.out.println("second non-repeat word: " + secondNonRepeatWord);
    }
}
