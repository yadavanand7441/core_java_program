package com.java.interview.practice3.java8.stream;

import java.util.Arrays;
import java.util.List;

public class RepeatingNonRepeatingWord {
    public static void main(String[] args) {

        List<String> list = List.of("Anand Kumar", "Rahul Kumar", "Anand Mohan");
        System.out.println("original list: " + list);

        /**
         * first non-repeat word
         *
         */
        String firstNonRepeatWord = list.stream().flatMap(str-> Arrays.stream(str.split(" "))).filter(ch->list.stream().flatMap(str->Arrays.stream(str.split(" "))
                .filter(c->c.equals(ch))).count()==1).skip(0).findFirst().orElse(null);
        System.out.println("firstNonRepeatWord: " + firstNonRepeatWord);

        /**
         * second non-repeat word
         */
        String secondNonRepeatWord = list.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(ch -> list.stream().flatMap(str -> Arrays.stream(str.split(" ")))
                .filter(c -> c.equals(ch)).count() == 1).skip(1).findFirst().orElse(null);
        System.out.println("secondNonRepeatWord: " + secondNonRepeatWord);

        /**
         * first repeat word
         *
         */
        String firstRepeatWord = list.stream().flatMap(str-> Arrays.stream(str.split(" "))).filter(ch->list.stream().flatMap(str->Arrays.stream(str.split(" "))
                .filter(c->c.equals(ch))).count()>1).skip(0).findFirst().orElse(null);
        System.out.println("firstRepeatWord: " + firstRepeatWord);

        /**
         * second repeat word
         */
        String secondRepeatWord = list.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(ch -> list.stream().flatMap(str -> Arrays.stream(str.split(" ")))
                .filter(c -> c.equals(ch)).count() >1).skip(1).findFirst().orElse(null);
        System.out.println("secondRepeatWord: " + secondRepeatWord);
    }
}
