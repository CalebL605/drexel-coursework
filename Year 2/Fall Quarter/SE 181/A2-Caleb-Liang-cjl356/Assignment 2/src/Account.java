public abstract class Account {

	private String id;
	private double balance;
	private double apr;

	public Account(String id, double balance, double apr) {
		this.id = id;
		this.balance = balance;
		this.apr = apr;
	}

	public String getID() {
		return id;
	}

	public double getBalance() {
		return balance;
	}

	public double getAPR() {
		return apr;
	}

	public void deposit(double amount) {
		balance += amount;
	}

	public void withdraw(double amount) {
		balance -= amount;
		if (balance < 0) {
			balance = 0;
		}
	}
}
