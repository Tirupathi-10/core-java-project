
package com.Multithreading;

class Resource1 {

	boolean isDelivery = false;

	synchronized void receiveFood() {

		System.out.println("Customer: Waiting for food.......");

		while (!isDelivery) {

			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		System.out.println("Customer: Received Food");
	}

	synchronized void deliveryFood() {

		System.out.println("DeliveryBoy: Preparing Food...........");

		isDelivery = true;

		System.out.println("DeliveryBoy: Food Delivered");

		notify();
	}
}

class Customer1 implements Runnable {

	Resource1 r;

	Customer1(Resource1 r) {
		this.r = r;
		Thread t1 = new Thread(this, "Customer");
		t1.start();
	}

	@Override
	public void run() {
		r.receiveFood();
	}
}

class Delivary implements Runnable {

	Resource1 r;

	Delivary(Resource1 r) {
		this.r = r;
		Thread t2 = new Thread(this, "Delivery");

		t2.start();
	}

	@Override
	public void run() {
		r.deliveryFood();
		
	}
}

public class LabTaskCustomer {

	public static void main(String[] args) {

		Resource1 r = new Resource1();

		Customer1 c = new Customer1(r);

		Delivary d = new Delivary(r);

		
	}
}
