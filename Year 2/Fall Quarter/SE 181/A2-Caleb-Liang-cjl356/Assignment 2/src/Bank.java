import java.util.HashMap;

public class Bank {

	private HashMap<String, Account> accounts;

	public Bank() {
		accounts = new HashMap<>();
	}

	public HashMap<String, Account> getAccounts() {
		return accounts;
	}

	public void addCheckingAccount(String id, double apr) {
		accounts.put(id, new Checking(id, apr));
	}

	public void addSavingsAccount(String id, double apr) {
		accounts.put(id, new Savings(id, apr));
	}

	public void addCDAccount(String id, double balance, double apr) {
		accounts.put(id, new CD(id, balance, apr));
	}
}
