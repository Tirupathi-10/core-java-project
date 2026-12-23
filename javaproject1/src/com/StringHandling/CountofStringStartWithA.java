package com.StringHandling;

import java.util.Arrays;
import java.util.List;

public class CountofStringStartWithA {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("Apple", "Amazon", "Java", "Angular", "Spring");
		int count[]= {0};
		
		words.forEach(s->{
			if(s.startsWith("A")) {
				count[0]++;
			}
		});
		System.out.println("Count :"+count[0]);

	}

}
