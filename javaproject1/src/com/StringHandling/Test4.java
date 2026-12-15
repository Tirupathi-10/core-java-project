package com.StringHandling;

//Count the frequency of each character in a String

public class Test4 {

	public static void main(String[] args) {
		String str = "java full stack programming";

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			int count = 0;
			if (str.indexOf(ch) == i) {
				for (int j = 0; j < str.length(); j++) {
					if (ch == str.charAt(j)) {
						count++;
					}
				}
				System.out.println(ch + "->" + count);
			}
		}

	}

}
