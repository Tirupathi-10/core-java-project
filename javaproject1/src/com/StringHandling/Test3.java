package com.StringHandling;

//Write a Java program to remove duplicate characters without using advanced methods.

public class Test3 {

	public static void main(String[] args) {
		String str = "Java Full Stack";

		String str2 = "";

		for (int i = 0; i < str.length(); i++) {
			char ch = str.toLowerCase().charAt(i);
			if (str2.indexOf(ch) == -1) {
				str2 += ch;

			}
		}
		System.out.println(str2);
	}

}
