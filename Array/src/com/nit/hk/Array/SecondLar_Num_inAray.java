package com.nit.hk.Array;

public class SecondLar_Num_inAray {

	public static void main(String[] args) {
		int a[] = {18, 23, 25, 15, 17, 12};
		int temp;

		// Sort the array in ascending order
		for(int i = 0; i < a.length; i++) {
			for(int j = i + 1; j < a.length; j++) {
				if(a[i] > a[j]) {
					temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}

		// After sorting, the second largest number will be at the second last index
		int secondLargest = a[a.length - 2];

		System.out.println("2nd Largest number is " + secondLargest);
	}
}
