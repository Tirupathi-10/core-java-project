package com.Collections;

import java.util.ArrayList;
import java.util.List;

//Use two variables: max and secondMax.
public class TestCollection02 {

	public static void main(String[] args) {

		int[] arr = { 25, 80, 45, 90, 60, 75, 100, 50 };

		List<Integer> li = new ArrayList<>();

		for (int a : arr) {
			li.add(a);
		}
		int max = li.get(0);
		int secondMax = li.get(0);
		int thirdMax = li.get(0);

		for (int l : li) {
			if (l > max) {
				thirdMax = secondMax;
				secondMax = max;
				max = l;

			} else if (l > secondMax && l < max) {
				thirdMax = secondMax;
				secondMax = l;
			} else if (l > thirdMax && l < secondMax) {
				thirdMax = l;
			}

		}
		System.out.println(max);
		System.out.println(secondMax);
		System.out.println(thirdMax);
	}

}
