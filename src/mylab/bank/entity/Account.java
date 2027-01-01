package mylab.bank.entity;

import mylab.bank.exception.InsufficientBalanceException;

public abstract class Account {
	private String accountNumber;
	private String ownerName;
	private double balance;
	
	public Account(String accountNumber, String ownerName, double balance) {
		this.accountNumber = accountNumber;
		this.ownerName = ownerName;
		this.balance = balance;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public String getOwnerName() { 
		return ownerName;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double balance) {
		this.balance += balance;
		System.out.println(balance + "원이 입금되었습니다. 현재 잔액: " + this.balance + "원");
	}
	
	public void withdraw(double balance) throws InsufficientBalanceException {
		if(this.balance < balance) {
			throw new InsufficientBalanceException("잔액이 부족합니다.");
		} else {
			this.balance -= balance;
			System.out.println(balance + "원이 출금되었습니다. 현재 잔액: " + this.balance + "원");
		}
	}
	
	@Override
	public String toString() { 
		return "계좌번호: " + accountNumber + ", 소유자: " + ownerName + ", 잔액: " + balance + "원";
	}
}
