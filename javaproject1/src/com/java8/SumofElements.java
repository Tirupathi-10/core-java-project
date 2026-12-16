package com.java8;

import java.util.Arrays;
import java.util.List;

public class SumofElements {
	public static void main(String[] args) {
		List<Integer> li = Arrays.asList(10, 20, 30, 40);
		int sum = li.stream().reduce(0, (a, b) -> a + b);
		System.out.println(sum);

	}

}
