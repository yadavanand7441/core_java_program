package com.java.interview.practice5.java17;

import java.util.logging.Logger;

public sealed class SealedClassExample permits Car,Bike{
}
final class Car extends SealedClassExample {

}
final class Bike extends SealedClassExample {
    public static void main(String[] args) {
        System.out.println("bike class");
    }
}
