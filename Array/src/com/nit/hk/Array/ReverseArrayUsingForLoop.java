package com.nit.hk.Array;

import java.util.Arrays;

class ReverseArrayUsingForLoop
{
	public static void main(String[] args) {
		
		int a[] = {2,5,1,8,2,3};

		for(int i=a.length-1; i>=0; i--)
		{
			System.out.println(a[i]);
		} 
	}
}
