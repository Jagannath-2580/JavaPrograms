package com.nit.hk.Interview;

public class Person {
    String name;
    int age;

    // Constructor with no arguments
    Person() {
        this.name = "Jaga";
        this.age = 25;
    }

    // Constructor with one argument
    Person(String name) {
        this.name = name;
        this.age = 28;
    }

    // Constructor with two arguments
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}


