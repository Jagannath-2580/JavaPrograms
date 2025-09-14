package com.nit.hk.Interview;

public class ConstructorOverloadingExample {

	    public static void main(String[] args) {
	        Person p1 = new Person();                  // Calls no-argument constructor
	        Person p2 = new Person("Rajesh");           // Calls one-argument constructor
	        Person p3 = new Person("Somu", 23);         // Calls two-argument constructor

	        p1.displayInfo();
	        p2.displayInfo();
	        p3.displayInfo();
	    }
	}

