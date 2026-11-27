package com.java.interview.practice3.java8.method_ref;

public class MethodRefMain {
    public static void main(String[] args) {

        MethodRefInter i1 = MethodRefAddUtil::addition;
        i1.operation(10,20);

        MethodRefInter i2 = MethodRefAddUtil::subtraction;
        i2.operation(20,10);
    }
}
