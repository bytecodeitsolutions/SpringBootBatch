package com.bytecode;

public class ThreadUsingLambda {

	public static void main(String[] args) {
		
		//Thread.currentThread().setPriority(101);
		
		Runnable r1 = () -> {
			
			System.out.println("Our Thread =" + Thread.currentThread().getName());
		    System.out.println("apna "+Thread.currentThread().getPriority());
		};

		 Thread t1 = new Thread(r1);
		 System.out.println("main "+Thread.currentThread().getPriority());
         t1.setPriority(10);
		t1.start();
		System.out.println("Main Thread =" + Thread.currentThread().getName());
	}

}
