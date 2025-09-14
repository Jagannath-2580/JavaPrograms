package com.nit.hk.practice;

import java.util.Scanner;

public class TablesUsingWhile {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the First number:");
		int a=sc.nextInt();
		System.out.println("Enter the Last number:");
		int b=sc.nextInt();
		System.out.println("Enter the Table number:");
		int c=sc.nextInt();
		
		while(a<=b) {
			System.out.println(c+"*"+a+"="+(c*a));
			a++;
			
		}
		
		
	}

}
