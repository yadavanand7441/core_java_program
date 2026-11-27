package com.java.interview.practice3.java8.method_ref;

public class ConstructorRefMain {
    public static void main(String[] args) {

        InterfaceCons ic1 = ConstructorRefUtil::new;
        ic1.operation1(20,10);
    }
}
