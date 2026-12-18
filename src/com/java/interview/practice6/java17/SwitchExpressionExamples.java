package com.java.interview.practice6.java17;

public class SwitchExpressionExamples {
    public static void main(String[] args) {

        int day = 3;
        String name = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            default -> "Invalid day";
        };
        System.out.println(name);

        String month = "JAN";
        String type = switch (month) {
            case "JAN, FEB, MAR" -> "winter";
            case "JUN, JUL, AUG" -> "summer";
            default -> "other";
        };
        System.out.println(type);

    }
}
