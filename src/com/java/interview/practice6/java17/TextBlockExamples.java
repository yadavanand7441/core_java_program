package com.java.interview.practice6.java17;

public class TextBlockExamples {
    public static void main(String[] args) {

        String str = """
                name: Anand Kumar,
                Age: 28,
                Address: Bihar
                """;

        System.out.println(str);

        var str1 = """
                age: 12
                name: tony
                Address: Patna
                """;
        System.out.println(str1);

        String name = "Anand";
        String msg = """
        Hello %s,
        Welcome to Java 17
        """.formatted(name);
        System.out.println(msg);
    }
}
