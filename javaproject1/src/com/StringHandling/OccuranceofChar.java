package com.StringHandling;

public class OccuranceofChar {

	public static void main(String[] args) {
		String str = "aabbccc";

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
