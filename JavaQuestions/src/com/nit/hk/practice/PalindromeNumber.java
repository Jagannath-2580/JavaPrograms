package com.nit.hk.practice;
import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number:");
		int num=sc.nextInt();
		int temp=num;
		int x=0;
		int y;
		
		while (temp != 0) {
		    y    = temp % 10;     // get last digit
		    x    = x * 10 + y;    // build reversed number
		    temp = temp / 10;     // remove last digit
		}

		if (num==x) {
			System.out.println(num + " is Palindrome number");	
		}
		else {
			System.out.println(num + " is not Palindrome number");
		}

	}

}
