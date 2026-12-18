package com.GutPractice;

import java.util.Scanner;

//2. characters.
//Example:
//Input:
//str = "programming"
//Output:
//r
//g
//m
//Constraint:
//Print each duplicate once
public class DuplicateStrings {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String: ");
		String str = sc.next().toLowerCase();
		String str1 = "";
		String duplicate = "";

//		for (int i = 0; i < str.length(); i++) {
//			char ch = str.charAt(i);
//			if (str1.indexOf(ch) == -1) {
//				str1 += ch;
//			} else {
//				duplicate += ch;
//			}
//
//		}
//		for (int i = 0; i < duplicate.length(); i++) {
//			char ch = duplicate.charAt(i);
//			System.out.println(ch);
//		}
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (str.indexOf(ch) != i) {
				continue;
			}
			for (int j = i + 1; j < str.length(); j++) {
				if (ch == str.charAt(j)) {
					System.out.println(str.charAt(j));
				}
			}
		}

	}

}
