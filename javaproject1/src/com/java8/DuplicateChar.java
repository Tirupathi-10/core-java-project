package com.java8;

public class DuplicateChar {

	public static void main(String[] args) {
		String str = "swiss";
		str.chars().filter(ch -> str.indexOf(ch) == str.lastIndexOf(ch)).findFirst()
				.ifPresent(ch -> System.out.println((char) ch));
	}

}
