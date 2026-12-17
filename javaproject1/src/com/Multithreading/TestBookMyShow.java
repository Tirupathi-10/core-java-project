package com.Multithreading;

class BookMyShow {
	int total_Tickets = 10;

	synchronized void bookMyTickets(String name, int tickets) {

		if (total_Tickets >= tickets) {
			System.out.println(tickets + " Tickets-Booked Succesfully By: " + name);
			total_Tickets -= tickets;
			System.out.println("The Remaining Tickets are Available :" + total_Tickets);
		} else {
			System.err.println("The Tickets are sold out !!");
			System.err.println("The Remaining Available Tickets are :" + total_Tickets);
		}

	}

}

class Customer extends Thread {
	String customerName;
	BookMyShow bms;
	int tickets;

	public Customer(String customerName, BookMyShow bms, int tickets) {
		this.customerName = customerName;
		this.bms = bms;
		this.tickets = tickets;
	}

	@Override
	public void run() {
		bms.bookMyTickets(customerName, tickets);

	}

}

public class TestBookMyShow {
	static BookMyShow bms = new BookMyShow();

	public static void main(String[] args) {
		System.out.println("Welcome to BookMyShow ");

		Customer c = new Customer("Ravi", bms, 5);
		c.start();
	
		Customer c2 = new Customer("sai", bms, 2);
		c2.start();
		Customer c1 = new Customer("Tiru", bms, 8);
		c1.start();

	}

}
