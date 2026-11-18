package com.java.interview.practice2.java8.stream;

import java.util.ArrayList;
import java.util.Arrays;

public class RepeatingNonRepeatingCharacter {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>(Arrays.asList("Anand Kumar", "Rahul Kumar", "Anand Mohan"));

        /**
         * Repeating examples start from here
         */
        Character firstRepeatingChar = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c)).filter(ch -> ch != ' ')
                .filter(ch -> list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                        .filter(c -> c != ' ').filter(c -> c.equals(ch)).count() > 1).skip(0)
                .findFirst().orElse(null);
        System.out.println("first repeat: " + firstRepeatingChar);

        Character secondRepeat = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c)).filter(ch -> ch != ' ')
                .filter(ch -> list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                        .filter(c -> c != ' ').filter(c -> c.equals(ch)).count() > 1).skip(1)
                .findFirst().orElse(null);
        System.out.println("second repeat character: " + secondRepeat);



        /**
         * Non-Repeating examples start from here
         */
        Character firstNonRepeatingCharacter = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c).filter(ch -> ch != ' '))
                .filter(ch -> list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                        .filter(c -> c != ' ').filter(c -> c.equals(ch)).count() == 1).skip(0).findFirst().orElse(null);

        System.out.println("firstNonRepeatingCharacter: " + firstNonRepeatingCharacter);

        Character secondNonRepeat = list.stream().flatMap(str -> str.toLowerCase().chars().mapToObj(c -> (char) c))
                .filter(ch -> ch != ' ').filter(ch -> list.stream().flatMap(str -> str.toLowerCase().chars()
                                .mapToObj(c -> (char) c)).filter(c -> c != ' ').filter(c -> c.equals(ch))
                        .count() == 1).skip(1).findFirst().orElse(null);
        System.out.println("secondNonRepeating: " + secondNonRepeat);
    }
}
