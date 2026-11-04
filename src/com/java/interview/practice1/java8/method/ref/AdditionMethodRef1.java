package com.java.interview.practice1.java8.method.ref;

public class AdditionMethodRef1 {
    public static void main(String[] args) {

        AdditionMethodRefInterface1 additionMethodRefInterface1 = AdditionMethodRefUtil1::add;
        additionMethodRefInterface1.mathOperation(4,2);

        AdditionMethodRefInterface1 sub1 =AdditionMethodRefUtil1::sub;
        sub1.mathOperation(4,2);

        AdditionMethodRefInterface1 mul1 =AdditionMethodRefUtil1::mul;
        mul1.mathOperation(4,2);

    }
}
