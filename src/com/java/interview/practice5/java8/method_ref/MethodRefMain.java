package com.java.interview.practice5.java8.method_ref;



public class MethodRefMain {
    public static void main(String[] args) {

        MethodRefInterface i = MethodRefUtil::add;
        i.maths(10, 20);

        MethodRefInterface i2 = ConstructorRefUtil::new;
        i2.maths(10, 10);
    }
}
