package com.bytecode;

public class AICDemo1 {

	public static void main(String[] args) {

		Thread t1 = new Thread() {

			@Override
			public void run() {
				System.out.println("our thread-1 " + Thread.currentThread().getName());
			}
		};

		Thread t2 = new Thread() {

			@Override
			public void run() {
				System.out.println("our thread-2 " + Thread.currentThread().getName());
			}
		};
		t1.start();
		t2.start();

		Thread t3 = new Thread();
		t3.start();

		System.out.println(t1.getClass().getName());
		System.out.println(t2.getClass().getName());

		System.out.println("main thread " + Thread.currentThread().getName());

	}

}
