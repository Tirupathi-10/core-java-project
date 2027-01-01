package com.dsapractice;

//Given an integer array of size N, count the total number of even and odd elements.
public class EvenAndOdd {

	public static void main(String[] args) {
		int arr[] = { 10, 15, 20, 25, 30, 35 };
		int even = 0;
		int odd = 0;

		for (int num : arr) {
			if (num % 2 == 0) {
				even++;
			} else {
				odd++;
			}
		}
		System.out.println("Even Count: "+even);
		System.out.println("Even Count: "+odd);
	}

}
