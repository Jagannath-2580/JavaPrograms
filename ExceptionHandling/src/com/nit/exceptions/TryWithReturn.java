package com.nit.exceptions;

public class TryWithReturn {
	public static void main(String[] args) {
		try {
			System.out.println("In try");
			return;
		}
		finally {
			System.out.println("In finally");
		}
		//System.out.println("After try/finally");    //CE: it causes a compile-time error because the control flow of the program cannot reach that statement.
	}

}
