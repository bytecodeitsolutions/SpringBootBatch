package com.bytecode;

public class NormalImpDemo1 {

	public static void main(String[] args) {
		Payment payment = Math::pow;

		//Payment payment2 = Math::max;
		
		

		System.out.println(payment.pay(100, 20));
		//System.out.println(payment2.pay(100, 20));
	}

}

class Test {
	static int m1(int a, int b) {
		return a + b;
	}
}

class Test1 {
	static int m2(int a, int b) {
		return a * b;
	}
}
