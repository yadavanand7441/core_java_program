package com.java.interview.practice2.java8.method.ref;

public class MethodRefAddition {
    public static void main(String[] args) {

        MethodRefInterface methodRefInterface = MethodRefAdditionUtil::sum;
        methodRefInterface.add(20,5);

        MethodRefInterface i = ConstructorMethodRefUtil::new;
        i.add(5,6);

    }
}
