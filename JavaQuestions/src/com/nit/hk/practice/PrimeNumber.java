package com.nit.hk.practice;
import java.util.Scanner;

public class PrimeNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number:");
		int x=sc.nextInt();
		int count=0;
		
		for(int i=2;i<x-1;i++) {
			if(x%i==0) {
				count=count+1;  
			}
		if(count==0) {
			System.out.println(x + " is prime");
			break;
		}
		else {
			System.out.println(x + " is not prime");
			break;
		}
	    }
		
		
		
	}

}
