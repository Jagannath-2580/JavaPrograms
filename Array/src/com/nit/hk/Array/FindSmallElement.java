package com.nit.hk.Array;

public class FindSmallElement {
	public static void main(String[] args) {
		int a[]= {10,14,8,15,17};
		int min=a[0];
		
		for(int i=0;i<a.length;i++) {
			
			if(min>a[i]) {
				min=a[i];
				
			}
			
		}
		
		System.out.println("minimum number is " + min);
	}

}
