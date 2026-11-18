package com.java.interview.practice2.java8.lambda_functional_interface;


public class AdditionFunctionalInterface {
    public static void main(String[] args) {

        FunctionalInterfaces functionalInterface =(a,b)->a+b;
        int sum = functionalInterface.operation(5, 2);
        System.out.println("sum: "+sum);

        FunctionalInterfaces interface1 = (a, b) -> a - b;
        int sub = interface1.operation(5, 2);
        System.out.println("sub: "+sub);


    }
}
