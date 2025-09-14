package com.nit.hk.practice;

import java.util.*;

public class MultiplicationTable {

		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the number:");
			int a=sc.nextInt();
			
			for(int i=1;i<=10;i++) {
				int b=a*i;
				System.out.println(a+"*"+i+"="+b);
				
			}


		}

	}
