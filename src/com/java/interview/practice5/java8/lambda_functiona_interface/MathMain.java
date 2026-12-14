package com.java.interview.practice5.java8.lambda_functiona_interface;

public class MathMain {
    public static void main(String[] args) {

        AddInterface i = (var a,var b)->{
            var c=a+b;
            return c;
        };
        System.out.println("Sum is: "+ i.maths(3,4));
    }
}
