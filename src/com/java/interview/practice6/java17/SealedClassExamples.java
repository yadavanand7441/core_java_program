package com.java.interview.practice6.java17;

import com.java.interview.practice5.java17.Person;

public sealed class SealedClassExamples permits Car, Bike{
    public SealedClassExamples() {
        System.out.println("main sealed class");
    }
    public void show(){
        System.out.println("show sealed class");
    }
}
final class Car extends SealedClassExamples{


    public Car() {
        System.out.println("new Car()");
    }
}
final class Bike extends SealedClassExamples{
    public static void main(String[] args) {
        System.out.println("new Bike()");

       SealedClassExamples b = new Bike();
       b.show();

    }
}
