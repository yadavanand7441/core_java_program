package com.java.interview.practice5.java17;

public record Person(int age, String name) {
    public static void main(String[] args) {
        System.out.println(p.age);
    }
    static Person p = new Person(12,"Anand");


}
