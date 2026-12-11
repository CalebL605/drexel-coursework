import java.util.Scanner;

import utils.Input;

public class SurveyManager extends Manager {
	private final Scanner scan;
	private Survey survey;

	// Constructor
	public SurveyManager() {
		scan = new Scanner(System.in);
	}

	// Display the survey menu and executes the command
	@Override
	public void displayMenu() {
		int command = 0;
		while (command != 8) {
			System.out.println("\n1) Create a new survey");
			System.out.println("2) Display an existing survey");
			System.out.println("3) Load an existing survey");
			System.out.println("4) Save the current survey");
			System.out.println("5) Take the current survey");
			System.out.println("6) Modify the current survey");
			System.out.println("7) Tabulate the current survey");
			System.out.println("8) Return to the previous menu");

			command = Input.readIntInRange(1, 8);

			if (command == 1) {
				create();
			} else if (command == 2) {
				display();
			} else if (command == 3) {
				load();
			} else if (command == 4) {
				save();
			} else if (command == 5) {
				take();
			} else if (command == 6) {
				modify();
			} else if (command == 7) {
				tabulate();
			}
		}
	}

	// Creates a new survey
	@Override
	public void create() {
		System.out.println("\nEnter the name for your survey: ");
		survey = new Survey(scan.nextLine().trim());
		displayCreateMenu();
	}

	// Creates a new question based on user input
	@Override
	public void createQuestion(String type) {
		createQuestionHelper(type, survey);
	}

	// Displays the survey
	@Override
	public void display() {
		if (survey == null) {
			System.out.println("\nYou must have a survey loaded in order to display it.");
		} else {
			survey.display();
		}
	}

	// Loads a survey from the save files
	@Override
	public void load() {
		try {
			System.out.println();
			survey = Survey.deserialize();
			System.out.println("\n\"" + survey.getName() + "\" has been loaded!");
		} catch (Exception e) {
			System.out.println("You must have a survey saved!");
		}
	}

	// Save a survey to the save directory
	@Override
	public void save() {
		if (survey == null) {
			System.out.println("\nYou must have a survey loaded in order to save it.");
		} else {
			try {
				Survey.serialize(survey);
				System.out.println("\n\"" + survey.getName() + "\" has been saved!");
			} catch (Exception e) {
				System.out.println("\nSomething went wrong, try again later.");
			}
		}
	}

	// Allows users to take a survey and store their responses
	@Override
	public void take() {
		if (survey == null) {
			System.out.println("\nYou must have a survey loaded in order to take it.");
			return;
		}

		System.out.println("\nStarting survey: " + survey.getName());
		takeResponses(survey, "survey");
		System.out.println("\nSurvey completed. Your responses have been saved.");
	}

	// Safely call the survey modification menu
	@Override
	public void modify() {
		if (survey == null) {
			System.out.println("\nYou must have a survey loaded in order to modify it.");
		} else {
			displayModifyMenu(survey);
		}
	}

	// Display the survey question modification menu and execute command
	@Override
	public void displayModifyQuestionMenu() {
		System.out.println("\nEnter the number of the question you wish to modify:");
		int questionNum = Input.readIntInRange(1, survey.getNumOfQuestions()) - 1;

		int command = 0;
		while (command != 5) {
			survey.displayQuestion(questionNum);
			System.out.println("\n1) Modify the prompt");
			System.out.println("2) Modify the choices");
			System.out.println("3) Modify the number of answers allowed");
			System.out.println("4) Modify the character limit");
			System.out.println("5) Return to the previous menu");

			command = Input.readIntInRange(1, 5);

			if (command == 1) {
				System.out.println("\nEnter a new prompt:");
				survey.modifyPrompt(questionNum, scan.nextLine().trim());
			} else if (command == 2) {
				modifyChoice(questionNum, survey);
			} else if (command == 3) {
				modifyAnswerCount(questionNum, survey);
			} else if (command == 4) {
				modifyCharacterLimit(questionNum, survey);
			}
		}
	}

	// Tabulate and display the responses for the survey
	@Override
	public void tabulate() {
		if (survey == null) {
			System.out.println("\nYou must have a survey loaded in order to tabulate it.");
		} else {
			survey.tabulate(ResponseCorrectAnswer.getSurveyPath());
		}
	}
}
