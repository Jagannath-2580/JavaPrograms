package com.nit.hk.Interview;

public class MethodOverloadingExample {

	    public static void main(String[] args) {
	        Calculator calc = new Calculator();

	        System.out.println("Sum of two integers: " + calc.add(5, 10));
	        System.out.println("Sum of three integers: " + calc.add(5, 10, 15));
	        System.out.println("Sum of two doubles: " + calc.add(5.5, 10.5));
	    }
	}


