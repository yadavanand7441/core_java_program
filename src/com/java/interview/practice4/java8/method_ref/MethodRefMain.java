package com.java.interview.practice4.java8.method_ref;

public class MethodRefMain {
    public static void main(String[] args) {

        MethodRefInterface i1 = MethodRefUtil::add;
        i1.operation(4,3);

        MethodRefInterface i2 = MethodRefUtil::sub;
        i2.operation(4,3);

        MethodRefInterface i3 = ConstructorRefUtil::new;
        i3.operation(4,3);
    }
}
