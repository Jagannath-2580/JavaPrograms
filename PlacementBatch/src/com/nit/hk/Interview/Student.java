package com.nit.hk.Interview;

public class Student {
    int id;
    String name;

    // Parameterized constructor
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Copy constructor
    Student(Student student) {
        this.id = student.id;
        this.name = student.name;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

    public static void main(String[] args) {
        // Create an original object
        Student original = new Student(1, "Alice");
        System.out.println("Original Object:");
        original.display();

        // Create a copy using the copy constructor
        Student copy = new Student(original);
        System.out.println("Copied Object:");
        copy.display();
    }
}

