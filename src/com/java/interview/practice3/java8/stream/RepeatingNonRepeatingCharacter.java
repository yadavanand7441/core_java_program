package com.java.interview.practice3.java8.stream;

import java.util.List;

public class RepeatingNonRepeatingCharacter {
    public static void main(String[] args) {

        List<String> list = List.of("Anand Kumar", "Rahul Kumar", "Anand Mohan");
        System.out.println("original list: " + list);

        /**
         * First-Non repeating character
         */
        Character firstNonRepeat = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> list.stream().flatMap(str -> str.toLowerCase()
                                .chars().mapToObj(c -> (char) c)).filter(c -> c != ' ').
                        filter(c -> c.equals(ch)).count() == 1).skip(0).findFirst().orElse(null);

        System.out.println("firstNonRepeat: " + firstNonRepeat);

        /**
         * Second-Non repeating character
         */
        Character secondNonRepeat = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> list.stream().flatMap(str ->
                                str.toLowerCase().chars().mapToObj(c -> (char) c)).filter(c -> c != ' ').filter(c -> c.equals(ch))
                        .count() == 1).skip(1).findFirst().orElse(null);
        System.out.println("secondNonRepeat: " + secondNonRepeat);




        /**
         * First repeating character
         */
        Character firstRepeat = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> list.stream().flatMap(str -> str.toLowerCase()
                                .chars().mapToObj(c -> (char) c)).filter(c -> c != ' ').
                        filter(c -> c.equals(ch)).count() > 1).skip(0).findFirst().orElse(null);

        System.out.println("firstRepeat: " + firstRepeat);

        /**
         * Second repeating character
         */
        Character secondRepeat = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> list.stream().flatMap(str ->
                                str.toLowerCase().chars().mapToObj(c -> (char) c)).filter(c -> c != ' ').filter(c -> c.equals(ch))
                        .count() > 1).skip(1).findFirst().orElse(null);
        System.out.println("secondRepeat: " + secondRepeat);
    }
}
