package com.Collections;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestCopyOnWriteArrayList {

	public static void main(String[] args) {
		List<String> li = new CopyOnWriteArrayList<>();
		li.add("Laptop");
		li.add("Mouse");
		li.add("keyBoard");
		li.add("Monitor");

		System.out.println("Old Cart Items: " + li);

		Iterator<String> itr = li.iterator();
		li.remove("Mouse");
		li.add("HeadPhones");
		System.out.println("Updated Cart Items: " + li);
		System.out.print("Old Cart Items: ");
		while (itr.hasNext()) {
			System.out.print(itr.next()+" ");
		}
		System.out.println();
		System.out.print("New Cart Items: ");
		Iterator<String> itr2 = li.iterator();
		while (itr2.hasNext()) {
			System.out.print(itr2.next()+" ");
		}
	}

}
