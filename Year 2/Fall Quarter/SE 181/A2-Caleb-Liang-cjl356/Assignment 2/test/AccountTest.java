import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AccountTest {

	public static final double AMOUNT = 100;
	Account account;

	@BeforeEach
	public void setUp() {
		account = new Checking("12345678", 5);
	}

	@Test
	public void depositing_twice_in_an_account_works() {
		account.deposit(AMOUNT);
		account.deposit(AMOUNT);
		assertEquals(AMOUNT * 2, account.getBalance());
	}

	@Test
	public void withdrawing_twice_in_an_account_works() {
		account.deposit(AMOUNT * 2);
		account.withdraw(AMOUNT);
		account.withdraw(AMOUNT);
		assertEquals(0, account.getBalance());
	}
}
