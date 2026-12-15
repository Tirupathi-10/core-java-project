package com.StringHandling;

import java.util.Scanner;

public class OccuranceofChar {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String: ");
		String str = sc.next();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (str.indexOf(ch) != i) {
				continue;
			}
			int count = 1;
			for (int j = i + 1; j < str.length(); j++) {
				if (ch == str.charAt(j)) {
					count++;
				}
			}
			System.out.println(str.charAt(i) + ":" + count);
		}
	}

}
