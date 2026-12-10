package com.bytecode;

class ThreadTest1 extends Thread {

	@Override
	public void run() {
     
		for (int i = 1; i <= 10; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Hello run method ::"+Thread.currentThread().getName());
		}
	}
	
	
}

public class ThreadDemo1 {

	public static void main(String[] args) {

		ThreadTest1 obj = new ThreadTest1();
	
		obj.start();

		for (int i = 1; i <= 3; i++) {
			System.out.println("Hello main method ::"+Thread.currentThread().getName());
		}

	}

}
