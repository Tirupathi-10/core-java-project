package com.dsapractice;

import java.util.HashSet;

public class DuplicateElements {

	public static void main(String[] args) {

		int arr[] = { 10, 20, 40, 30, 50, 10 };

		HashSet<Integer> seen = new HashSet<>();
		HashSet<Integer> duplicates = new HashSet<>();

		for (int num : arr) {

			if (!seen.add(num)) {
				duplicates.add(num);
			}
		}

		if (duplicates.isEmpty()) {
			System.out.println(-1);
		} else {

			for (int num : arr) {

				if (duplicates.remove(num)) {
					System.out.print(num + " ");
				}
			}
		}
	}
}