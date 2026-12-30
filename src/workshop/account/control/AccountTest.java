package workshop.account.control;

import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
	public static void main(String[] args) {
		// Account 객체생성
		System.out.println("Account 객체셍성");

		// try/catch 구문 선언
		try {
			Account account = new Account();

			// 고객번호 : “A1100”, 계좌번호 : “221-22-3477”, 잔액 : 100000
			account.setCustId("A1100");
			account.setAcctId("221-22-3477");
			account.deposit(100000);
			account.withdraw(1000);

			System.out.println("고객번호 = " + account.getCustId());
			System.out.println("계좌번호 = " + account.getAcctId());
			System.out.println("잔액 = " + account.getBalance());

			Account account2 = new Account("A2100", "221-22-4577", 10000);
			System.out.println("고객번호 = " + account2.getCustId());
			System.out.println("계좌번호 = " + account2.getAcctId());
			System.out.println("잔액 = " + account2.getBalance());

			/*
			 * toString() 메서드 호출하기 workshop.account.entity.Account@2a139a55 결과가 출력되면 - 부모
			 * 클래스 Object의 toString() 메서드가 호출된 것임 Account [custId=A2100, acctId=221-22-4577,
			 * balance=10000] 결과가 출력되면 - Account의 toString() 메서드가 호출된 것임 *
			 */
			// withdraw() 호출
			account2.withdraw(20000);
			System.out.println(account2);
		} catch (InsufficientBalanceException e) {
			System.err.println("Error 메시지 " + e.getMessage() + " " + e.getCurrentBalance());
		}

	}
}