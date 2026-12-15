package com.StringHandling;

//Count the number of words in a String.
public class Test2 {

	public static void main(String[] args) {
		String str = "Java is a programming language";
		int count = 1;

		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);

			if (c == ' ') {
				count++;
			}

		}
		System.out.println(count);

	}
}
