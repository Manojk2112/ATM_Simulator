package AccountDetail;

import java.util.ArrayList;

class Account {
	private double balance;
	private ArrayList<Transaction> history;
	public Account(double initialBalance) {
		this.balance=initialBalance;
		this.history=new ArrayList<>();
	}
	public double getBalance() {
		return balance;
	}
	public void deposit(double amount) {
		balance+=amount;
		history.add(new Transaction("Deposit",amount));
	}
	public boolean withdraw(double amount) {
		if (amount<=balance) {
			balance-=amount;
			history.add(new Transaction("Withdraw",amount));
			return true;
		}
		return false;
	}
	public void showHistory() {
		System.out.println("--- Transaction History ---");
		for(Transaction t:history) {
			System.out.println(t);
		}
	}
}
