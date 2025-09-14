package com.nit.hk.Array;

public class PrintArrayUsingDoWhile {
	public static void main(String[] args) {
		int[] a= {10,20,30,40,50};
		int i=0;
		
		do {
			
			System.out.println(a[i]+"");
			i++;
			
		} while (i<a.length);
	}

}
