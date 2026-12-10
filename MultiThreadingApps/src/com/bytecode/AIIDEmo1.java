package com.bytecode;

public class AIIDEmo1 {

	public static void main(String[] args) {
		
		Runnable r1=new Runnable() {

			@Override
			public void run() {
				
				System.out.println(Thread.currentThread().getName());
			}
			
			
		};
		
		Runnable r2=new Runnable() {

			@Override
			public void run() {
				System.out.println(Thread.currentThread().getName());
				
			}
			
			
		};
        
		Thread t1=new Thread(r1);
		t1.start();
		Thread t2=new Thread(r2);
		t2.start();
		System.out.println(Thread.currentThread().getName());
		
		System.out.println(r1.getClass().getName());
	}

}
