package com.hk;

public class StringExample {
    public static void main(String[] args) {
        String s = "Hello";
        s.concat(" Java");
        System.out.println(s); // Hello (unchanged)

        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" Java");
        System.out.println(sb); // Hello Java (changed)

        StringBuilder sb2 = new StringBuilder("Hi");
        sb2.append(" World");
        System.out.println(sb2); // Hi World
    }
}
