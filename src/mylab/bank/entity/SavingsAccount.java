package mylab.bank.entity;

public class SavingsAccount extends Account {
	private double interestRate;
	
	public SavingsAccount(String accountNumber, String ownerName, double balance, double interestRate) {
		super(accountNumber, ownerName, balance);
		this.interestRate = interestRate;
	}
	
	public double getInterestRate() {
		return interestRate;
	}
	
	public void applyInterest() {
		double interest = getBalance() * interestRate / 100;  // 이자 계산
		deposit(interest);   // 이자 입금
		System.out.println("이자 " + interest + "원이 적용되었습니다. 현재 잔액: " + getBalance() + "원");
	}
	
	public String toString() {
		return super.toString() + ", 이자율: " + interestRate + "%";
	}
}
