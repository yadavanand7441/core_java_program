package com.java.interview.practice3.java8.method_ref;

public class ConstructorRefUtil {

    int x, y;

    public ConstructorRefUtil(int x, int y) {
        this.x = x;
        this.y = y;
        getSum(x, y);
    }

    public static void getSum(int a, int b) {
        int c = a + b;
        System.out.println(" addition of two number using constructor-ref concept: "+c);

    }
}
