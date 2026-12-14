package com.java.interview.practice5.java11;
@FunctionalInterface
public interface PrivateMethodInterface {
    abstract int method(int x, int y);
    default void info(String m)
    {
        log("INFO", m);
    }
    default void error(String m)
    {
        log("ERROR", m);
    }
    private void log(String level, String m) {   // private method, Java 9
        System.out.println(level + ": " + m);
    }
}
