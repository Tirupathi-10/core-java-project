package com.GutPractice;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayRev {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size: ");
		int n = sc.nextInt();
		System.out.println("Enter the Elements in the Array: ");
		int[] arr = new int[n];

		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		int left = 0;
		int right = arr.length - 1;

		while (left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;

			left++;
			right--;
		}

		System.out.println("Reversed Array: " + Arrays.toString(arr));
	}

}
