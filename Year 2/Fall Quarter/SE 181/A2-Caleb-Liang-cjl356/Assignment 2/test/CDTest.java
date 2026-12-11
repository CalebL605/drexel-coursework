import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CDTest {

	public static final double BASE_BALANCE = 1000;
	public static final int APR = 5;
	public static final double AMOUNT = 100;
	CD cd;

	@BeforeEach
	public void setUp() {
		cd = new CD("12345678", BASE_BALANCE, APR);
	}

	@Test
	public void cd_account_with_supplied_starting_balance() {
		assertEquals(BASE_BALANCE, cd.getBalance());
	}

	@Test
	public void apr_is_supplied_when_account_is_created() {
		assertEquals(APR, cd.getAPR());
	}

	@Test
	public void deposit_$100_into_the_cd_account() {
		cd.deposit(AMOUNT);
		assertEquals(BASE_BALANCE + AMOUNT, cd.getBalance());
	}

	@Test
	public void withdraw_$100_from_the_cd_account() {
		cd.deposit(AMOUNT);
		cd.withdraw(AMOUNT);
		assertEquals(BASE_BALANCE, cd.getBalance());
	}

	@Test
	public void withdraw_$100_from_the_cd_account_does_not_go_below_zero() {
		cd.withdraw(BASE_BALANCE + AMOUNT);
		assertEquals(0, cd.getBalance());
	}
}
