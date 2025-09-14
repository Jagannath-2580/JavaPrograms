package com.nit.hk.practice;

public class WhileLoop_2 {
	// Java program to illustrate while loop
		public static void main(String args[])
		{
			int x = 1, sum = 0;

			// Exit when x becomes greater than 4
			while (x <= 10) {
				// summing up x
				sum = sum + x;

				// Increment the value of x for
				// next iteration
				x++;
				System.out.println("Summation: " + sum);
			}
			//System.out.println("Summation: " + sum);
		}


}
