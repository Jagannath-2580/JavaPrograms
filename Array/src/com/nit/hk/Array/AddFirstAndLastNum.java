package com.nit.hk.Array;

class AddFirstAndLastNum
{
	public static int sum(int[] a)
	{
		int sum = a[0]+a[a.length-1];
		return sum;
	}
	public static void main(String[] args) 
	{
		int a[]={1,2,3,4};

		System.out.println(sum(a));
		
	}
}