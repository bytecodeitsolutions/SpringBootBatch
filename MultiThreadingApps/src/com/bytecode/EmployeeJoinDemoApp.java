package com.bytecode;

class EmployeeVerfictaion extends Thread {
	@Override
	public void run() {
		System.out.println("Employee verified");
	}
}

class AttendenceVerification extends Thread {
	@Override
	public void run() {
		try {
			EmployeeJoinDemoApp.employeeVerfictaion.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Attendence verified");
	}
}

class SalaryCalulation extends Thread {
	@Override
	public void run() {
		try {
			EmployeeJoinDemoApp.attendenceVerification.join();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		System.out.println("Salary calculated");
	}
}

class Payment1 extends Thread {
	@Override
	public void run() {
		try {
			EmployeeJoinDemoApp.calulation.join();
		} catch (InterruptedException e) {
		
			e.printStackTrace();
		}
		System.out.println("Salary credit to employee account");
	}
}

public class EmployeeJoinDemoApp {
	static AttendenceVerification attendenceVerification = null;
	static EmployeeVerfictaion employeeVerfictaion = null;
	static SalaryCalulation calulation = null;
	static Payment1 payment1 = null;

	public static void main(String[] args) {
		employeeVerfictaion = new EmployeeVerfictaion();
		attendenceVerification = new AttendenceVerification();
		calulation = new SalaryCalulation();
		payment1 =new Payment1();
		employeeVerfictaion.start();
		
		attendenceVerification.start();
		calulation.start();
		payment1.start();
	}

}
