package mylab.bank.control;

import mylab.bank.entity.Bank;
import mylab.bank.entity.SavingsAccount;

public class BankDemo {
	public static void main(String[] args) {
		Bank bank = new Bank();
		
		System.out.println(bank.createSavingsAccount("홍길동", 10000, 3.0));
		System.out.println(bank.createCheckingAccount("김철수", 20000, 5000));
		System.out.println(bank.createSavingsAccount("이영희", 30000, 2));
		
		System.out.println();
		bank.printAllAccounts();

		System.out.println();
		try {
			System.out.println("=== 입금/출금 테스트 ===");
			bank.deposit("AC1000", 5000);
			bank.withdraw("AC1001", 3000);
		} catch(Exception e) {
			System.out.println("오류 발생: " + e.getMessage());
		}
		
		System.out.println();
		try {
			System.out.println("=== 이자 적용 테스트 ===");
			SavingsAccount account = (SavingsAccount)bank.findAccount("AC1000");
			account.applyInterest();
		} catch (Exception e) {
			System.out.println("오류 발생: " + e.getMessage());
		}
		
		System.out.println();
		try {
			System.out.println("=== 계좌 이체 테스트 ===");
			bank.transfer("AC1002", "AC1001", 5000);
		} catch (Exception e) {
			System.out.println("오류 발생: " + e.getMessage());
		}
		
		System.out.println();
		bank.printAllAccounts();
		
		// 출금 한도 초과
		try {
			bank.withdraw("AC1001", 50000);
		} catch (Exception e) {
			System.out.println("예외 발생: " + e.getMessage());
		}

		// 출금 한도 초과
		try {
			bank.withdraw("AC1001", 10000);
		} catch (Exception e) {
			System.out.println("예외 발생: " + e.getMessage());
		}

		// 없는 계좌 찾기
		try {
			bank.findAccount("AC9999");
		} catch (Exception e) {
			System.out.println("예외 발생: " + e.getMessage());
		}
	}
}
