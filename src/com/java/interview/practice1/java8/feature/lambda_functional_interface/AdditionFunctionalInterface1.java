package com.java.interview.practice1.java8.feature.lambda_functional_interface;

public class AdditionFunctionalInterface1 {
    public static void main(String[] args) {

        FunctionalInterface1 functionalInterface1 =(a,b)->a+b;
        int sum = functionalInterface1.add(6, 2);
        System.out.println("addition of two numbers is: "+sum);

        FunctionalInterface1.sub(6, 2);
        FunctionalInterface1.mul(6, 2);
        FunctionalInterface1.div(6, 2);

    }
}
