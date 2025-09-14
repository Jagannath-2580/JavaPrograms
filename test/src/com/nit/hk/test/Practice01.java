package com.nit.hk.test;

public class Practice01 {
	
	int add(int a,int b) {
		int c=a+b;
		return c;
	}
	public static void main(String[] args) {
		int x = new Practice01().add(24,93);
		System.out.println(x);
		
		Practice01 d = new Practice01();
		int y = d.add(88, 45);
		System.out.println(y);
		
	}

}
