package com.java.interview.practice5.java8.stream;

import java.util.List;

public class RepeatingNonRepeatingCharacter {
    public static void main(String[] args) {

        List<String> stringList = List.of("Anand Kumar", "Rahul Kumar", "Anand Mohan");

        /**
         * first non-repeating character
         */
        Character firstNonRepeat = stringList.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> stringList.stream().flatMap(str -> str.toLowerCase()
                                .chars().mapToObj(c -> (char) c)).filter(c -> c != ' ').filter(c -> c.equals(ch))
                        .count() == 1).skip(0).findFirst().orElse(null);
        System.out.println("firstNonRepeat = " + firstNonRepeat);

        /**
         * second non-repeating character
         */
        Character secondNonRepeat = stringList.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> stringList.stream().flatMap(str -> str.toLowerCase()
                                .chars().mapToObj(c -> (char) c)).filter(c -> c != ' ')
                        .filter(c -> c.equals(ch)).count() == 1).skip(1).findFirst().orElse(null);
        System.out.println("secondNonRepeat = " + secondNonRepeat);

        /**
         * first repeating character
         */
        Character firstRepeat = stringList.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> stringList.stream().flatMap(str -> str.toLowerCase()
                                .chars().mapToObj(c -> (char) c)).filter(c -> c != ' ')
                        .filter(c -> c.equals(ch)).count() > 1).skip(0).findFirst().orElse(null);
        System.out.println("firstRepeat = " + firstRepeat);

        /**
         * first repeating character
         */
        Character secondRepeat = stringList.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> stringList.stream().flatMap(str -> str.toLowerCase()
                                .chars().mapToObj(c -> (char) c)).filter(c -> c != ' ')
                        .filter(c -> c.equals(ch)).count() > 1).skip(1).findFirst().orElse(null);
        System.out.println("secondRepeat = " + secondRepeat);
    }
}
