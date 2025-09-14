package com.nit.hk.Exception;

public class Tricky01 {
	static int x=10;
	public static void main(String[] args) {
		int x=20;
		new Tricky01();
		System.out.println(new Tricky01().x);
	}
	{
		x=30;
	}
	

}
