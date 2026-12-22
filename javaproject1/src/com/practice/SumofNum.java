package com.practice;

public class SumofNum {

	public static void main(String[] args) {
		int num = 12345;
		int sum = 0;
		while (num > 0) {
			int rem = num % 10;
			sum += rem;
			num = num / 10;
		}
		System.out.println("Sum of the Number: "+sum);

	}

}
