import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CheckingTest {

	public static final double BASE_BALANCE = 0;
	public static final int APR = 5;
	public static final int AMOUNT = 100;
	Checking checking;

	@BeforeEach
	public void setUp() {
		checking = new Checking("12345678", APR);
	}

	@Test
	public void checking_account_with_starting_balance_of_zero() {
		assertEquals(BASE_BALANCE, checking.getBalance());
	}

	@Test
	public void apr_is_supplied_when_checking_account_is_created() {
		assertEquals(APR, checking.getAPR());
	}

	@Test
	public void deposit_$100_into_the_checking_account() {
		checking.deposit(AMOUNT);
		assertEquals(AMOUNT, checking.getBalance());
	}

	@Test
	public void withdraw_$100_from_the_checking_account() {
		checking.deposit(AMOUNT);
		checking.withdraw(AMOUNT);
		assertEquals(BASE_BALANCE, checking.getBalance());
	}

	@Test
	public void withdraw_$100_from_the_checking_account_does_not_go_below_zero() {
		checking.withdraw(AMOUNT);
		assertEquals(BASE_BALANCE, checking.getBalance());
	}
}
