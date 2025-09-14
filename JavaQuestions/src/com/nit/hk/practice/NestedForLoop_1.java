package com.nit.hk.practice;

import java.util.Iterator;

public class NestedForLoop_1 {
	public static void main(String[] args) {
		//by using for loop
		/*int num=12345;
		
		for(int i=1;i<=5;i++) {
			System.out.println(num);	//OP : 12345 5 times
		}*/
		for(int i=1;i<=5;i++) {
			for (int j=1;j<=5;j++) {
				System.out.println("12345 ");
				
			}
			System.out.println();
			break;
			
		}
	}
}
