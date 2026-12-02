package com.StringHandling;

import java.util.Scanner;

public class Isomorphic {

	public static boolean isomorphic(String s1, String s2) {
		if (s1.length() != s2.length()) {
			return false;
		}
		;
		for (int i = 0; i < s1.length(); i++) {
			if (s1.indexOf(s1.charAt(i)) != s2.indexOf(s2.charAt(i))) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the First String: ");
		String s1 = sc.next();
		System.out.println("Enter the second String: ");
		String s2 = sc.next();

		if (isomorphic(s1, s2)) {
			System.out.println("Given Strings are Isomorphic");
		} else {
			System.err.println("Given String are not Isomorphic ");
		}

	}

}
