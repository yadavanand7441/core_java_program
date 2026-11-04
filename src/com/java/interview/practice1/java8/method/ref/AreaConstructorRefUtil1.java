package com.java.interview.practice1.java8.method.ref;

public class AreaConstructorRefUtil1 {

    double x,y;
    public AreaConstructorRefUtil1(double x, double y) {
        this.x = x;
        this.y = y;
        areaOfRectangle(x, y);
    }
    public static  void areaOfRectangle(double x, double y){
        double areaOfRectangle = x*y;
        System.out.println("Area of rectangle is: " + areaOfRectangle);
    }




}
