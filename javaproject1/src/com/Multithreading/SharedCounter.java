package com.Multithreading;

class Counter {
	int count = 0;

	synchronized void increament() {
		count++;
	}

}

class MyThread extends Thread {
	Counter c;

	MyThread(Counter c) {
		this.c = c;

	}

	@Override
	public void run() {
		for (int i = 1; i <= 1000; i++) {
			c.increament();
		}
	}
}

public class SharedCounter {

	public static void main(String[] args) {

		Counter c = new Counter();

		MyThread t1 = new MyThread(c);
		MyThread t2 = new MyThread(c);

		t1.start();
		t2.start();

		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("Final Count: " + c.count);
	}

}
