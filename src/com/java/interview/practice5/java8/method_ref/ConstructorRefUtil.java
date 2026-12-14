package com.java.interview.practice5.java8.method_ref;

public class ConstructorRefUtil {

    int a, b;
    public ConstructorRefUtil(int a, int b) {
        this.a = a;
        this.b = b;
        getSum(a, b);
    }


    public static void getSum(int a, int b){
        int c = a+b;
        System.out.println("sum is: "+c);
    }
}
