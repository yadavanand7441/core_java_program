package com.java.interview.practice6.java8.method_ref;

public class ConstructorRefUtil {

    int x, y;

    public ConstructorRefUtil(int x, int y) {
        this.x = x;
        this.y = y;
        getSum(x, y);
    }

    public void getSum(int a, int b) {
        int sum = a + b;
        System.out.println("Sum of " + a + " and " + b + " is = " + sum);
    }
}
