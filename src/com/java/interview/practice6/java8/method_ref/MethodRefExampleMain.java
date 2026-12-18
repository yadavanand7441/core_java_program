package com.java.interview.practice6.java8.method_ref;


public class MethodRefExampleMain {
    public static void main(String[] args) {

        MethodRefInterface mr = ConstructorRefUtil::new;
        mr.mathOperation(8, 4);

        MethodRefInterface methodRefInter = MethodRefUtil::addTwoNumbers;
        methodRefInter.mathOperation(4, 6);
    }
}
