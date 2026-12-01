package com.ExceptionHandling;

import java.util.Scanner;

class InvalidPasswordException extends Exception {
	InvalidPasswordException(String msg) {
		super(msg);

	}
}

public class PassWord {
	public static void main(String[] args) throws InvalidPasswordException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the PassWord:");
		String passWord = sc.next();

		if (passWord.length() < 8) {
			throw new InvalidPasswordException("Password Should Contain atleast 8 characters");
		} else {
			System.out.println("Password Accepted");
		}

	}

}
