package com.ExceptionHandling;

import java.util.Scanner;

class InvalidAgeException extends Exception {

	InvalidAgeException(String s) {
		super(s);
	}
}

public class Registration {

	public static void main(String[] args) throws InvalidAgeException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Age:");
		int age = sc.nextInt();

		if (age < 18) {
			throw new InvalidAgeException("Age Should be Greater than 18");
		} else {
			System.out.println("Registration Successfully");
		}

	}

}
