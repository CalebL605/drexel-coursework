import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CommandValidatorTest {
	CommandValidator commandValidator;
	University university;

	@BeforeEach
	public void setUp() {
		university = new University();
		commandValidator = new CommandValidator(university);
	}

	@Test
	public void valid_command() {
		boolean actual = commandValidator.validate("create bv49 Boris Valerstein");
		assertTrue(actual);
	}

	@Test
	public void duplicate_quick_id_is_invalid() {
		university.addStudent("bv49", "");
		boolean actual = commandValidator.validate("create bv49 Boris Valerstein");
		assertFalse(actual);
	}

	@Test
	public void unenroll_from_course_not_enrolled_in_is_invalid() {
		university.addStudent("bv49", "");
		boolean actual = commandValidator.validate("unenroll bv49 CS100");
		assertFalse(actual);
	}
}
