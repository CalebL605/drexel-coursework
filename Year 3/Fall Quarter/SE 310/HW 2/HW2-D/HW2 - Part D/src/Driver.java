import utils.Input;

public class Driver {

	// main method, nothing else needed
	public static void main(String[] args) {
		displayMenu();
	}

	// Display menu
	public static void displayMenu() {
		int command = 0;
		while (command != 3) {
			System.out.println("\n1) Survey");
			System.out.println("2) Test");
			System.out.println("3) Quit");

			command = Input.readIntInRange(1, 3);

			if (command < 3) {
				Manager manager = getManager(command);
				manager.displayMenu();
			}
		}
	}

	// Choose the correct manager
	public static Manager getManager(int num) {
		if (num == 1) {
			return new SurveyManager();
		} else {
			return new TestManager();
		}
	}
}
