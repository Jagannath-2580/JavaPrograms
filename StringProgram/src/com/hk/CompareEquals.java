package com.hk;

public class CompareEquals {
    
    public static void main(String[] args) {
        String s1 = new String("Java");
        String s2 = new String("Java");
    

        System.out.println(s1 == s2);      // false (different objects in heap)
        System.out.println(s1.equals(s2)); // true  (same content)
    }
}
