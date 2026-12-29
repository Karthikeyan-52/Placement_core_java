package day9;

public class banking {
	private int accnumber;
	private String name;
	private String type;
	private double balance;
	banking(){
		accnumber=0;
		name="unknown";
		type="nil";
		balance=0.0;
	}
	banking(int accno,String name,String type,double bal){
		this.accnumber=accno;
		this.name=name;
		this.type=type;
		this.balance=bal;
	}
	void display() {
		System.out.println("Account Number : "+accnumber);
		System.out.println("Account Name : "+name);
		System.out.println("Account Type : "+type);
		System.out.println("Balance : "+balance);
		System.out.println();
	}
	public double getbalance() {
		return balance;
	}
	public void setbalance(double balance) {
		this.balance=balance;
	}
	private void deposit(double amount) {
		balance+=amount;
	}
	public void depositpub(double amount) {
		deposit(amount);
	}
}
