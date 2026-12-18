package com.GutPractice;

//1. Given an array of strings, find the longest common prefix.
//Example:
//Input:
//["flower","flow","flight"]
//Output:
//fl
//Constraint:
//Time Complexity: O(n × m)

public class LongPrefix {

	public static void main(String[] args) {
		String[] arr = { "flower", "flow", "flight" };

		String prefix = "";

		for (int i = 0; i < arr[0].length(); i++) {
			char ch = arr[0].charAt(i);
			for (int j = 1; j < arr.length; j++) {
				if (i >= arr[j].length() || arr[j].charAt(i) != ch) {
					System.out.println(prefix);
					return;
				}
			}
			prefix += ch;
		}
		System.out.println(prefix);

	}

}
