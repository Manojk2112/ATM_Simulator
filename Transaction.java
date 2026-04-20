package AccountDetail;

import java.util.Date;

class Transaction {
	String type;
	double amount;
	String date;
	public Transaction(String type , double amount) {
		this.type=type;
		this.amount=amount;
		this.date=new Date().toString();
	}
	public String toString() {
		return date+" | "+type+": "+amount;
	}
	
}
