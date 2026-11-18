package com.java.interview.practice2.java8.method.ref;

public class ConstructorMethodRefUtil {
    int a,b;
    public ConstructorMethodRefUtil(int a,int b){
        this.a=a;
        this.b=b;
        getSum(a,b);
    }
    public static void getSum(int x, int y){
        int sum=x+y;
        System.out.println("sum of two number is: "+sum);
    }
}
