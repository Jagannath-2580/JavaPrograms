package com.nit.hk;
public class PrimitiveType
{
	int a = 100; //Instance Variable
	static int b = 200; //class Variable
	
	public void m1(int c)
	{
		int d = 400; 
		System.out.println("Paramdeter Variable :"+c);
		System.out.println("Local variable "+d);
		
	}

	public static void main(String[] args) 
	{
		PrimitiveType p = new PrimitiveType();
		System.out.println("Instance Variable :"+p.a);
		System.out.println("Class Variable :"+PrimitiveType.b);
		p.m1(300);

	}
}

