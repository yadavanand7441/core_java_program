package com.java.interview.practice6.java8.stream;

import java.util.Arrays;
import java.util.List;

public class RepeatingNonRepeatingCharacter {
    public static void main(String[] args) {

        List<String> list = Arrays.asList("Anand Kumar", "Rahul Kumar", "Anand Mohan");

        /**
         * first repeating character
         */
        Character firstRepeat = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> list.stream().flatMap(str -> str.toLowerCase()
                                .chars().mapToObj(c -> (char) c)).filter(c -> c != ' ')
                        .filter(c -> c.equals(ch)).count() > 1).skip(0).findFirst().orElse(null);
        System.out.println("First repeat: " + firstRepeat);

        /**
         * second repeating character
         */
        Character secondRepeat = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> list.stream().flatMap(str -> str.toLowerCase()
                                .chars().mapToObj(c -> (char) c)).filter(c -> c != ' ')
                        .filter(c -> c.equals(ch)).count() > 1).skip(1).findFirst().orElse(null);
        System.out.println("Second repeat: " + secondRepeat);

        /**
         * first non-repeating character
         */
        Character firstNonRepeat = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> list.stream().flatMap(str -> str.toLowerCase()
                                .chars().mapToObj(c -> (char) c)).filter(c -> c != ' ')
                        .filter(c -> c.equals(ch)).count() == 1).skip(0).findFirst().orElse(null);
        System.out.println("First non-repeat: " + firstNonRepeat);

        /**
         * second non-repeating character
         */
        Character secondNonRepeat = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> list.stream().flatMap(str -> str.toLowerCase()
                                .chars().mapToObj(c -> (char) c)).filter(c -> c != ' ')
                        .filter(c -> c.equals(ch)).count() == 1).skip(1).findFirst().orElse(null);
        System.out.println("Second non-repeat: " + secondNonRepeat);
    }
}
