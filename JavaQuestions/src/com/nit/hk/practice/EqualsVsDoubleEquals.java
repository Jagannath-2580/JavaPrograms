package com.nit.hk.practice;

public class EqualsVsDoubleEquals {
    public static void main(String[] args) {
        // Two different String objects with the same content
        String str1 = new String("Hello");
        String str2 = new String("Hello");

        // Comparing references with '=='
        System.out.println("str1 == str2: " + (str1 == str2)); // false

        // Comparing content with 'equals'
        System.out.println("str1.equals(str2): " + str1.equals(str2)); // true

        // Another string that references the same object as str1
        String str3 = str1;

        // Comparing str1 and str3 with '=='
        System.out.println("str1 == str3: " + (str1 == str3)); // true
    }
}
