package com.java.interview.practice6.java11;

public interface PrivateMethodInterface {

    default void add(int a, int b) {
        int c = a + b;
        maths("sum: ", c);
    }

    default void subtract(int a, int b) {
        int c = a - b;
        maths("diff: ", c);
    }

    private void maths(String message, int sum) {
        System.out.println(message + ": " + sum);
    }



}
