package com.Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class TestMap01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Map<Character, Integer> m = new HashMap<>();
		int max = 0;
		char maxChar = ' ';

		System.out.println("Enter the String: ");
		String s = sc.nextLine();
		char[] c = s.toCharArray();

		for (char c1 : c) {
			if (m.containsKey(c1)) {
				m.put(c1, m.get(c1) + 1);

			} else {
				m.put(c1, 1);
			}
		}
		Set<Entry<Character, Integer>> entries = m.entrySet();
		for (Entry<Character, Integer> entry : entries) {
			System.out.println(entry.getKey() + "->" + entry.getValue());
		}
		for (Entry<Character, Integer> entry : entries) {
			if (entry.getValue() >= max) {
				max = entry.getValue();
				maxChar = entry.getKey();
			}
		}
		System.out.println("Maximum Occuring Characher: " + maxChar);
		System.out.println("Maximum Occurances: " + max);

		for (Entry<Character, Integer> entry : entries) {
			if (entry.getValue() == max) {
				System.out.println(entry.getKey() + "-" + entry.getValue());
			}
		}
		
	}

}
