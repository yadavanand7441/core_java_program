package com.java.interview.practice1.java8.method.ref;

import java.util.List;
import java.util.Optional;

public class AreaConstructorRef1 {
    public static void main(String[] args) {

        AreaConstructorRefInterface1 rectangle = AreaConstructorRefUtil1::new;
        rectangle.areaCalculator(3,2);

        AreaConstructorRefInterface1 triangle = AreaConstructorRefUtil1::new;
        triangle.areaCalculator(3.2,2.4);

        Optional<String> s = Optional.of("anand");
        Optional<String> s1 = Optional.of("anand");
        Optional<String> s2 = Optional.of("anand");

        List.of(s,s1,s2).forEach(System.out::println);

    }
}
