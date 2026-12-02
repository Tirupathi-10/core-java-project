package com.StringHandling;

public class Practice {
//	1. Reverse a String
	public static void main(String[] args) {

		String str = "Hello World";

		String rev = "";

		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			rev = c + rev;
//			rev += c;
		}
		System.out.println("Reverse String: " + rev);

	}

}
