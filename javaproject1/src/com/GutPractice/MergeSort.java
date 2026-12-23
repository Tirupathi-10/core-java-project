package com.GutPractice;

public class MergeSort {

	public static void main(String[] args) {

		int[] arr = { 38, 12, 27, 43, 9, 31 };

		System.out.println("Before Sorting:");

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

		mergeSort(arr, 0, arr.length - 1);

		System.out.println("\nAfter Sorting:");

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}

	// Divide the array
	public static void mergeSort(int[] arr, int start, int end) {

		if (start < end) {

			int mid = (start + end) / 2;

			mergeSort(arr, start, mid);

			mergeSort(arr, mid + 1, end);

			merge(arr, start, mid, end);
		}
	}

	// Merge the divided arrays
	public static void merge(int[] arr, int start, int mid, int end) {

		int n1 = mid - start + 1;
		int n2 = end - mid;

		int[] left = new int[n1];
		int[] right = new int[n2];

		for (int i = 0; i < n1; i++) {
			left[i] = arr[start + i];
		}

		for (int j = 0; j < n2; j++) {
			right[j] = arr[mid + 1 + j];
		}

		int i = 0, j = 0, k = start;

		while (i < n1 && j < n2) {

			if (left[i] <= right[j]) {
				arr[k] = left[i];
				i++;
			} else {
				arr[k] = right[j];
				j++;
			}

			k++;
		}

		while (i < n1) {
			arr[k] = left[i];
			i++;
			k++;
		}

		while (j < n2) {
			arr[k] = right[j];
			j++;
			k++;
		}
	}

}
