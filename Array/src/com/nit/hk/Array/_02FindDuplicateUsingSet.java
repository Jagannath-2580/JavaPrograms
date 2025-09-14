package com.nit.hk.Array;

import java.util.HashSet;
import java.util.Set;

public class _02FindDuplicateUsingSet {
	public static void main(String[] args) {
		int[] arr= {3,4,5,6,6,7,3};
		
		
		Set<Integer> b = new HashSet<Integer>();
		for(int no:arr) {
			if(b.add(no) == false) {
				
				System.out.println("Duplicate No:"+ no);
				
			}
			
		}
		
	}
}

