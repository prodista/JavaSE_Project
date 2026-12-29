package workshop.account.entity;

import workshop.account.exception.InsufficientBalanceException;

public class Account {
	// 고객번호
	private String custId;
	// 계좌번호
	private String acctId;
	// 잔액
	private int balance;

	// default constructor
	public Account() {
		System.out.println(this.getClass().getName() + " 기본생성자 호출됨");
	}

	// 생성자 중복정의 (overloaded constructor)
	public Account(String custId, String acctId, int balance) {
		this.custId = custId;
		this.acctId = acctId;
		this.balance = balance;
	}

	// getter, setter method 선언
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

	// 입금
	public void deposit(int amount) {
		this.balance += amount;
	}

	// 출금
	public void withdraw(int amount) throws InsufficientBalanceException {
		if (amount > this.balance) {
			// InsufficientBalanceException 강제로 발생시킴
			throw new InsufficientBalanceException("잔액이 부족합니다. 현재 잔액은= ", this.balance);
		}
		this.balance -= amount;
	}

	// Object 부모 클래스가 상속해준 toString() 메서드를 재정의(overriding)하기
	@Override
	public String toString() {
		return "Account [custId=" + custId + ", acctId=" + acctId + ", balance=" + balance + "]";
	}

}