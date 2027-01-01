package com.dsapractice;

//Given an integer array of size N, find the largest element without using sorting.
public class LargeElement {

	public static void main(String[] args) {
		int arr[] = { 10, 50, 30, 90, 20 };
		int large = Integer.MIN_VALUE;

		for (int num : arr) {
			if (num > large) {
				large = num;
			}
		}
		System.out.println("Largest ELement: "+large);
	}

}
