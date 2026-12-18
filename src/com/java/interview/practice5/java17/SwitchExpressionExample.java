package com.java.interview.practice5.java17;

public class SwitchExpressionExample {
    public static void main(String[] args) {

        int day =3;
        String name = switch (day) {
            case 1-> "Monday";
            case 2-> "Tuesday";
            case 3-> "Wednesday";
            case 4-> "Thursday";
            default -> "Invalid day";
        };
        System.out.println(name);

        String month = "JAN";
        String type = switch (month) {
            case "DEC", "JAN", "FEB" -> "Winter";
            case "JUN", "JUL", "AUG" -> "Summer";
            default -> "Other";
        };
        System.out.println(type);

    }


}
