package com.java.interview.practice6.java17;


public record PersonRecord(String name, int age) {
    public static void main(String[] args) {
        System.out.println(p.name+" "+p.age);

    }
    static PersonRecord p = new PersonRecord("Anand Kumar",28);

};
