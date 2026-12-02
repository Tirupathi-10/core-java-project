package com.StringHandling;

import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String: ");
		String name = sc.next();
		String rev = "";

//		for (int i = name.length() - 1; i >= 0; i--) {
//			rev = rev + name.charAt(i);
//		}
//		if (temp.equalsIgnoreCase(rev)) {
//			System.out.println("Given String is Palindrome");
//		} else {
//			System.out.println("Given String is Not a Palindrome");
//		}
		for (int i = 0; i < name.length() ; i++) {
			char c = name.charAt(i);
			rev = c + rev;

		}
		if (rev.equalsIgnoreCase(name)) {
			System.out.println("Given String is Palindrome");
		} else {
			System.out.println("Given String is Not a Palindrome");
		}
	}

}
