package com.bytecode.main;

import com.bytecode.entity.Account;
import com.bytecode.entity.Customer;

public class MainApp {

	public static void main(String[] args) {
		Account a1 = new Account(1111, 10000);

		Customer c1 = new Customer("Raja", a1);
		Customer c2 = new Customer("Rani", a1);

		Runnable r1 = () -> {
			c1.withDraw(7000);
		};

		/*
		 * Runnable r2 = () -> { c1.withDraw(8000); };
		 */

		Thread t1 = new Thread(r1);
		t1.setName(c1.getName());

		Thread t2 = new Thread(r1);
		t2.setName(c2.getName());

		t1.start();
		t2.start();
	}

}
