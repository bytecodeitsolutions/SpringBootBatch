package com.bytecode.entity;

public class Customer {
	private String name;
	private Account account;

	public Customer(String name, Account account) {
		this.name = name;
		this.account = account;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public Customer(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Customer [name=" + name + "]";
	}

	public synchronized void withDraw(int amount) {
		System.out.println(hashCode());
		name = Thread.currentThread().getName();
		if (amount <= account.getBalance()) {
			System.out.println(
					name + " paid " + amount + " using account " + account.getAccountNumber() + " successfully");
		} else {
			System.out.println("Insufficient balance");
		}
		double bal = account.getBalance() - amount;
		account.setBalance(bal);
	}

}
