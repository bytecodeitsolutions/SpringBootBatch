package com.bytecode;

class MyThread implements Runnable {

	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.println("Our Thread logic " + Thread.currentThread().getName());
		}

	}

}

public class OurRunnable {
	public static void main(String[] args) {
		MyThread mt=new MyThread();
		Thread t1=new Thread();
		Thread t2=new Thread(mt);
		t2.run();
		
		for (int i = 0; i < 5; i++) {
			System.out.println("Main Thread logic " + Thread.currentThread().getName());
		}
	}
}
