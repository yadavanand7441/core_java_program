package com.java.interview.practice3.java8.lambda_functional_interface;

import com.java.interview.practice2.java8.lambda_functional_interface.AdditionFunctionalInterface;

public class AdditionLambdaFuncInterface {
    public static void main(String[] args) {


        AdditionInterface i1=(a,b)->a+b;
        System.out.println("addition of two number is: "+i1.operation(20,10));
        
        AdditionInterface i2= (a,b)->a-b;
        System.out.println("subtraction of two number is: "+i2.operation(20,10));

        AdditionInterface i3= (a,b)-> a*b;
        System.out.println("multiplication pf two numbers: "+ i3.operation(20,10));

        AdditionInterface i4 = (a,b)-> a/b;
        System.out.println("division pf two numbers: "+ i4.operation(20,10));
    }
}
