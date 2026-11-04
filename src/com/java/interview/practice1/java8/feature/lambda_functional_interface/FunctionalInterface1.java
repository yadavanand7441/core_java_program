package com.java.interview.practice1.java8.feature.lambda_functional_interface;

@FunctionalInterface
public interface FunctionalInterface1 {

    abstract int add(int a,int b);

    static void sub(int x, int y){
        int sub=x-y;
        System.out.println("subtraction of two numbers is: "+sub);
    }
    static void mul(int a,int b){
        int mul=a*b;
        System.out.println("multiplication of two numbers is: "+mul);
    }
    static void div(int a,int b){
        int div=a/b;
        System.out.println("division of two numbers is: "+div);
    }
}
