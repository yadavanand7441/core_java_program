package com.java.interview.practice4.java8.lambda_functional_interface;

public class AdditionOfTwoNumber {
    public static void main(String[] args) {

        AdditionInterface i1 = (a,b)->a+b;
        System.out.println("sum of two numbers: "+i1.operation(4,3));

        AdditionInterface i2 = (a,b)->a-b;
        System.out.println("subtraction of two numbers: "+i2.operation(4,3));
    }
}
