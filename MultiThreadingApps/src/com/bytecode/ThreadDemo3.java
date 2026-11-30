package com.bytecode;

class OurThread extends Thread {

	@Override
	public void run() {
		
		for (int i = 0; i < 5; i++) {
			System.out.println("goli mar do==within run method " + Thread.currentThread().getName());
		}
	}
}

public class ThreadDemo3 {

	public static void main(String[] args) {

		OurThread obj = new OurThread();
		
		Thread obj1 = new Thread(obj);
		
		obj1.start();
		 
		obj.start();
		
		//obj.m1();

		for (int i = 0; i < 5; i++) {
			System.out.println("within main method " + Thread.currentThread().getName());
		}
	}

}
/*
 * case-1: obj.start===obj.run
 * 
 * case-2:
 * 
 * Case-3:
 * 
 * Case-4:
 * 
 * Case-5:
 * 
 * Case-6:
 * 
 * Case-7:
 * 
 * Case-8:
 * 
 * Case-9:
 * 
 * Case-10:
 * 
 * Case-11:
 * 
 */
