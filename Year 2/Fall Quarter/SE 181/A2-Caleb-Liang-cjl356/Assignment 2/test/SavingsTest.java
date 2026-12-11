import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SavingsTest {

	public static final double BASE_BALANCE = 0;
	public static final int APR = 5;
	public static final double AMOUNT = 100;
	Savings savings;

	@BeforeEach
	public void setUp() {
		savings = new Savings("12345678", APR);
	}

	@Test
	public void savings_account_with_starting_balance_of_zero() {
		assertEquals(BASE_BALANCE, savings.getBalance());
	}

	@Test
	public void apr_is_supplied_when_savings_account_is_created() {
		assertEquals(APR, savings.getAPR());
	}

	@Test
	public void deposit_$100_into_the_savings_account() {
		savings.deposit(AMOUNT);
		assertEquals(AMOUNT, savings.getBalance());
	}

	@Test
	public void withdraw_$100_from_the_savings_account() {
		savings.deposit(AMOUNT);
		savings.withdraw(AMOUNT);
		assertEquals(BASE_BALANCE, savings.getBalance());
	}

	@Test
	public void withdraw_$100_from_the_savings_account_does_not_go_below_zero() {
		savings.withdraw(AMOUNT);
		assertEquals(BASE_BALANCE, savings.getBalance());
	}
}
