package com.nit.hk.Array;

public class FindMissingNo {
	public static void main(String[] args) {
		
		int[] a= {1,2,3,4,5,6,7,9,10};
		System.out.println(a.length);
		
		int expected_no=a.length+1;
		int total_sum=expected_no*(expected_no+1)/2;
		
		int sum=0;
		for(int i=0;i<a.length;i++) {
			
			sum=sum+a[i];
		}
		
		System.out.println("Missing no is:"+(total_sum-sum));
		
	}

}
