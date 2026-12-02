package com.ExceptionHandling;

import java.util.Scanner;

class DuplicateUsernameException extends Exception {
	DuplicateUsernameException(String msg) {
		super(msg);
	}
}

public class UserName {

	public static void main(String[] args) throws DuplicateUsernameException {
		Scanner sc = new Scanner(System.in);
		String[] userName = { "Tiru@123", "Sai@123", "Hari@234", "Veeru@123", "Karthik@123" };
		System.out.println("Enter the Username");
		String s = sc.next();
		for (String user : userName) {
			if (s.equalsIgnoreCase(user)) {
				throw new DuplicateUsernameException("UserName ALready Exixts");
			} else {
				System.out.println("Account Created Successfully");
				break;
			}
		}

	}

}
