package com.StringHandling;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class PossiblePalindromes {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String: ");
		String s = sc.next();

		LinkedHashSet<String> lhs = new LinkedHashSet<String>();

		for (int i = 0; i < s.length(); i++) {
			for (int j = i + 2; j <= s.length(); j++) {
				String sub = s.substring(i, j);
				String rev = new StringBuilder(sub).reverse().toString();
				
				if(sub.equals(rev)) {
					lhs.add(rev);
				}
			}
			
		}
		System.out.println(lhs);

	}

}
