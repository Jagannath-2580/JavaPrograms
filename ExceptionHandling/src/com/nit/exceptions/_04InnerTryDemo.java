package com.nit.exceptions;

public class _04InnerTryDemo {
	public static void main(String[] args) {
		try {
			System.out.println("In Outer Try");
			try {
				System.out.println("In Inner Try");
				System.out.println(10/0);
			}
			catch(ArithmeticException e) {
				System.out.println("In Inner Catch");
				System.out.println(10/0);
			}
			System.out.println("After Inner try/catch");
		}
		catch(NumberFormatException e) {
			System.out.println("In Outer catch");
			
		}
		System.out.println("After outer try/catch");
	}

}
