import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankTest {

	public static final String ID_EXAMPLE_ONE = "12345678";
	public static final String ID_EXAMPLE_TWO = "87654321";
	public static final int APR = 5;
	public static final int BASE_BALANCE = 1000;
	Bank bank;

	@BeforeEach
	public void setUp() {
		bank = new Bank();
	}

	@Test
	public void bank_is_empty_when_created() {
		assertTrue(bank.getAccounts().isEmpty());
	}

	@Test
	public void one_account_added_successfully_into_bank() {
		bank.addCheckingAccount(ID_EXAMPLE_ONE, APR);
		assertEquals(1, bank.getAccounts().size());
	}

	@Test
	public void two_account_added_successfully_into_bank() {
		bank.addSavingsAccount(ID_EXAMPLE_ONE, APR);
		bank.addCDAccount(ID_EXAMPLE_TWO, BASE_BALANCE, APR);
		assertEquals(2, bank.getAccounts().size());
	}

	@Test
	public void correct_account_retrieved_from_bank() {
		bank.addCheckingAccount(ID_EXAMPLE_ONE, APR);
		assertEquals(ID_EXAMPLE_ONE, bank.getAccounts().get(ID_EXAMPLE_ONE).getID());
	}

	@Test
	public void correct_account_gets_deposited() {
		bank.addCheckingAccount(ID_EXAMPLE_ONE, APR);
		bank.getAccounts().get(ID_EXAMPLE_ONE).deposit(100);
		assertEquals(100, bank.getAccounts().get(ID_EXAMPLE_ONE).getBalance());
	}

	@Test
	public void correct_account_gets_withdrawn() {
		bank.addCDAccount(ID_EXAMPLE_ONE, BASE_BALANCE, APR);
		bank.getAccounts().get(ID_EXAMPLE_ONE).withdraw(BASE_BALANCE);
		assertEquals(0, bank.getAccounts().get(ID_EXAMPLE_ONE).getBalance());
	}

	@Test
	public void account_can_get_deposited_twice() {
		bank.addCheckingAccount(ID_EXAMPLE_ONE, APR);
		bank.getAccounts().get(ID_EXAMPLE_ONE).deposit(100);
		bank.getAccounts().get(ID_EXAMPLE_ONE).deposit(100);
		assertEquals(200, bank.getAccounts().get(ID_EXAMPLE_ONE).getBalance());
	}

	@Test
	public void account_can_get_withdrawn_twice() {
		bank.addCDAccount(ID_EXAMPLE_ONE, BASE_BALANCE, APR);
		bank.getAccounts().get(ID_EXAMPLE_ONE).withdraw(500);
		bank.getAccounts().get(ID_EXAMPLE_ONE).withdraw(500);
		assertEquals(0, bank.getAccounts().get(ID_EXAMPLE_ONE).getBalance());
	}
}
