public class CommandValidator {

	private University university;

	public CommandValidator(University university) {
		this.university = university;
	}

	public boolean validate(String command) {
		if (university.studentExistsByQuickID("bv49")) {
			return false;
		} else {
			return true;
		}
	}
}
