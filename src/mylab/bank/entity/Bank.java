package mylab.bank.entity;

import java.util.ArrayList;
import java.util.List;

import mylab.bank.exception.AccountNotFoundException;
import mylab.bank.exception.InsufficientBalanceException;

public class Bank {
	private List<Account> accounts;
	private int nextAccountNumber;
	
	public Bank() {
		accounts = new ArrayList<>();
		nextAccountNumber = 1000;
		System.out.println("=== 계좌 생성 ===");
	}
	
	// 저축 계좌 생성 
	public String createSavingsAccount(String ownerName, double balance, double interestRate) {
		Account account = new SavingsAccount("AC" + nextAccountNumber, ownerName, balance, interestRate);
		nextAccountNumber++;
		accounts.add(account);
		return "저축 계좌가 생성되었습니다: " + account.toString();
	}
	
	// 체킹 계좌 생성 
	public String createCheckingAccount(String ownerName, double balance, double withdrawalLimit) {
		Account account = new CheckingAccount("AC" + nextAccountNumber, ownerName, balance, withdrawalLimit);
		nextAccountNumber++;
		accounts.add(account);
		return "체킹 계좌가 생성되었습니다: " + account.toString();
	}
	
	// 계좌 찾기 
	public Account findAccount(String accountNumber) throws AccountNotFoundException {
		for(Account target : accounts) {
			if(target.getAccountNumber().equals(accountNumber)) {
				return target;
			}
		}
		 throw new AccountNotFoundException("계좌번호 " + accountNumber + "에 해당하는 계좌를 찾을 수 없습니다.");
	}
	
	// 계좌 찾아서 입금 
	public void deposit(String accountNumber, double amount) throws AccountNotFoundException {
		Account account = findAccount(accountNumber);
		account.deposit(amount);
	}
	
	// 계좌 찾아서 출금 
	public void withdraw(String accountNumber, double amount) throws AccountNotFoundException, InsufficientBalanceException {
		Account account = findAccount(accountNumber);
		account.withdraw(amount);
	}
	
	// 송금 계좌에서 출금, 입금 계좌에 입금 
	public void transfer(String fromAccountNumber, String toAccountNumber, double amount) throws AccountNotFoundException, InsufficientBalanceException {
		Account fromAccount = findAccount(fromAccountNumber);
		Account toAccount = findAccount(toAccountNumber);
		
		fromAccount.withdraw(amount);
		toAccount.deposit(amount);
		System.out.println(amount + "원이 " + fromAccountNumber + "에서 " + toAccountNumber + "로 송금되었습니다.");
	}
	
	// 모든 계좌 정보 
	public void printAllAccounts() {
		System.out.println("=== 모든 계좌 목록 ===");
		for(Account account : accounts) {
			System.out.println(account.toString());
		}
		System.out.println("===================");
	}
	
}
