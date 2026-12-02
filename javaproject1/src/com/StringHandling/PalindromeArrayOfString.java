package com.StringHandling;

import java.util.Scanner;

public class PalindromeArrayOfString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size:");
		int n = sc.nextInt();
		System.out.println("Enter the Names:");
		String[] names = new String[n];

		for (int i = 0; i < names.length; i++) {
			names[i] = sc.next();
		}

		for (int i = 0; i < n; i++) {
			boolean status = isPalindrome(names[i]);
			System.out.print(names[i] + ":" + status + "  ");

		}

	}

	public static boolean isPalindrome(String name) {
		boolean flag = false;
		String rev = "";
		for (int i = name.length() - 1; i >= 0; i--) {
			rev = rev + name.charAt(i);
		}
		if (name.equalsIgnoreCase(rev)) {
			flag = true;
		}
		return flag;
	}

}
