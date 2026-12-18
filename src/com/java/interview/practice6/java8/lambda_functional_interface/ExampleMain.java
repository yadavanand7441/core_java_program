package com.java.interview.practice6.java8.lambda_functional_interface;

public class ExampleMain {
    public static void main(String[] args) {

        Interface i = (a,b)-> (a+ b);
        System.out.println("addition is: "+i.math(4,6));

        Interface i1 = (a,b)-> (a - b);
        System.out.println("subtract is; "+i1.math(7,2));
    }
}
