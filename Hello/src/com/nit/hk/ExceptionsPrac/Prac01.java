package com.nit.hk.ExceptionsPrac;

public class Prac01 {
	public static void main(String[] args) {
		for(int i=1;i<=10;i++) {
			System.out.println("\nIn loop:"+i);
		    try {
			  System.out.println("a");
			  if(i==5) {
				 break;
			  }
		    }
			
		    finally {
			  System.out.println("c");
		    }
		    System.out.println("d");
	    }
		System.out.println("e");
		
	}
}
