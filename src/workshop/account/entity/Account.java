package workshop.account.entity;

public class Account {
	private String custId; // 고객 번호
	private String acctId; // 계좌 번호
	private int balance; // 잔액
	
	// 기본 생성자
	public Account() { 
		System.out.println(this.getClass().getName() + " 기본생성자 호출");
	}
	
	//생성자 중복 정의 (overloaded constructor)
	public Account(String custId, String acctId, int balance) {
		this.custId = custId;
		this.acctId = acctId;
		this.balance = balance;
	}

	
	
	// getter, setter
	public String getCustId() {
		return custId;
	} 
	
	public void setCustId(String custId) {
		this.custId = custId;
	}
	
	public String getAcctId() {
		return acctId;
	}

	public void setAcctId(String acctId) {
		this.acctId = acctId;
	}
	
	public int getBalance() {
		return balance;
	}
	
	
	//입금
	public void deposit(int amount) {
		this.balance += amount;
	}
	
	//출금
	public void withdraw(int amount) {
		this.balance -= amount;
	}
}
