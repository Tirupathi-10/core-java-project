package com.StringHandling;

//Count vowels and consonants in a String.
public class Test1 {

	public static void main(String[] args) {
		String str = "Java Full Stack programming";

		int vowelCount = 0;
		int consonantCount = 0;

		for (int i = 0; i < str.length(); i++) {
			char c = str.toLowerCase().charAt(i);
			if (c >= 'a' && c <= 'z') {
				if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
					vowelCount++;
				} else {
					consonantCount++;
				}
			}
		}
		System.out.println("Vowel Count: " + vowelCount);
		System.out.println("Consonant Count: " + consonantCount);
	}

}
