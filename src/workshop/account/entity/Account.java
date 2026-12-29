package workshop.account.entity;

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
	public void withdraw(int amount) {
		this.balance -= amount;
	}

}