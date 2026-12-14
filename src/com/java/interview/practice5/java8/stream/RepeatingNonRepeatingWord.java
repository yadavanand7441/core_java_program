package com.java.interview.practice5.java8.stream;

import java.util.Arrays;
import java.util.List;

public class RepeatingNonRepeatingWord {
    public static void main(String[] args) {

        List<String> stringList = List.of("Anand Kumar", "Rahul Kumar", "Anand Mohan");

        /**
         * first non-repeating word
         */
        String firstNonRepeat = stringList.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(ch -> stringList.stream()
                        .flatMap(str -> Arrays.stream(str.split(" "))).filter(c -> c.equals(ch)).count() == 1).skip(0)
                .findFirst().orElse(null);
        System.out.println("firstNonRepeat:" + firstNonRepeat);

        /**
         * second non-repeating word
         */
        String secondNonRepeat = stringList.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(ch -> stringList.stream()
                        .flatMap(str -> Arrays.stream(str.split(" "))).filter(c -> c.equals(ch)).count() == 1).skip(1)
                .findFirst().orElse(null);
        System.out.println("secondNonRepeat:" + secondNonRepeat);


        /**
         * first repeating word
         */
        String firstRepeat = stringList.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(ch -> stringList.stream()
                        .flatMap(str -> Arrays.stream(str.split(" "))).filter(c -> c.equals(ch)).count() > 1).skip(0)
                .findFirst().orElse(null);
        System.out.println("firstRepeat:" + firstRepeat);

        /**
         * second repeating word
         */
        String secondRepeat = stringList.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(ch -> stringList.stream()
                        .flatMap(str -> Arrays.stream(str.split(" "))).filter(c -> c.equals(ch)).count() > 1).skip(1)
                .findFirst().orElse(null);
        System.out.println("secondRepeat:" + secondRepeat);
    }
}
