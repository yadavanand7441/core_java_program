package com.java.interview.practice3.java8.stream;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyOfCharacter {
    public static void main(String[] args) {

        List<String> list = List.of("Anand Kumar", "Rahul Kumar", "Anand Mohan");
        System.out.println("original list: "+list);

        Map<Character,Long>frq= list.stream().flatMap(str->str.toLowerCase().chars().mapToObj(c->(char)c)).filter(ch->ch!=' ')
                .collect(Collectors.groupingBy(ch->ch,Collectors.counting()));
        System.out.println(frq);
    }
}
