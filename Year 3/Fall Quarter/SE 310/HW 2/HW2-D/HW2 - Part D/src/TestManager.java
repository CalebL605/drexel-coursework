import java.util.ArrayList;
import java.util.Scanner;

import question.*;
import utils.Input;

public class TestManager extends Manager {
	public final Scanner scan;
	public Test test;

	// Constructor
	public TestManager() {
		scan = new Scanner(System.in);
	}

	// Display the test menu and executes the command
	@Override
	public void displayMenu() {
		int command = 0;
		while (command != 10) {
			System.out.println("\n1) Create a new test");
			System.out.println("2) Display an existing test without correct answers");
			System.out.println("3) Display an existing test with correct answers");
			System.out.println("4) Load an existing test");
			System.out.println("5) Save the current test");
			System.out.println("6) Take the current test");
			System.out.println("7) Modify the current test");
			System.out.println("8) Tabulate the current test");
			System.out.println("9) Grade a test");
			System.out.println("10) Return to the previous menu");

			command = Input.readIntInRange(1, 10);

			if (command == 1) {
				create();
			} else if (command == 2) {
				display();
			} else if (command == 3) {
				displayWithAnswer();
			} else if (command == 4) {
				load();
			} else if (command == 5) {
				save();
			} else if (command == 6) {
				take();
			} else if (command == 7) {
				modify();
			} else if (command == 8) {
				tabulate();
			} else if (command == 9) {
				grade();
			}
		}
	}

	// Create test
	@Override
	public void create() {
		System.out.println("\nEnter the name for your test: ");
		test = new Test(scan.nextLine().trim());
		displayCreateMenu();
	}

	// Create question and establish answers
	@Override
	public void createQuestion(String type) {
		createQuestionHelper(type, test);

		ArrayList<String> questionAnswers = new ArrayList<>();
		if (type.equals("essay")) {
			questionAnswers.add(type);
		}

		System.out.println("\nEnter the correct answer(s):");
		questionAnswers.addAll(promptForAnswer(test.getNumOfQuestions() - 1, test));
		test.storeQuestionAnswers(questionAnswers);
	}

	// Display test without answers
	@Override
	public void display() {
		if (test == null) {
			System.out.println("\nYou must have a test loaded in order to display it.");
		} else {
			test.display();
		}
	}

	// Display test with answers
	public void displayWithAnswer() {
		if (test == null) {
			System.out.println("\nYou must have a test loaded in order to display it.");
		} else {
			test.displayWithAnswers();
		}
	}

	// Load test from save files
	@Override
	public void load() {
		try {
			System.out.println();
			test = Test.deserialize();
			System.out.println("\n\"" + test.getName() + "\" has been loaded!");
		} catch (Exception e) {
			System.out.println("You must have a test saved!");
		}
	}

	// Save test to save files
	@Override
	public void save() {
		if (test == null) {
			System.out.println("\nYou must have a test loaded in order to save it.");
		} else {
			try {
				Test.serialize(test);
				System.out.println("\n\"" + test.getName() + "\" has been saved!");
			} catch (Exception e) {
				System.out.println("\nSomething went wrong, try again later.");
			}
		}
	}

	// Take the test
	@Override
	public void take() {
		if (test == null) {
			System.out.println("\nYou must have a test loaded in order to take it.");
			return;
		}

		System.out.println("\nStarting test: " + test.getName());
		takeResponses(test, "test");
		System.out.println("\nTest completed. Your responses have been saved.");
	}

	// Modify the test
	@Override
	public void modify() {
		if (test == null) {
			System.out.println("\nYou must have a test loaded in order to modify it.");
		} else {
			displayModifyMenu(test);
		}
	}

	// Display test question modification menu and execute command
	@Override
	public void displayModifyQuestionMenu() {
		System.out.println("\nEnter the number of the question you wish to modify:");
		int questionNum = Input.readIntInRange(1, test.getNumOfQuestions()) - 1;

		int command = 0;
		while (command != 6) {
			test.displayQuestionWithAnswer(questionNum);
			System.out.println("\n1) Modify the prompt");
			System.out.println("2) Modify the choices");
			System.out.println("3) Modify the number of answers allowed");
			System.out.println("4) Modify the character limit");
			System.out.println("5) Modify the answer");
			System.out.println("6) Return to the previous menu");

			command = Input.readIntInRange(1, 6);

			if (command == 1) {
				System.out.println("\nEnter a new prompt:");
				test.modifyPrompt(questionNum, scan.nextLine().trim());
			} else if (command == 2) {
				modifyChoice(questionNum, test);
			} else if (command == 3) {
				modifyAnswerCount(questionNum, test);
			} else if (command == 4) {
				modifyCharacterLimit(questionNum, test);
			} else if (command == 5) {
				modifyAnswer(questionNum);
			}
		}
	}

	// Modify a test question's answer count based on user input
	@Override
	public void modifyAnswerCount(int questionNum, Survey survey) {
		super.modifyAnswerCount(questionNum, survey);

		Question question = survey.getQuestion(questionNum);
		if (!(question instanceof TrueFalse || question instanceof Matching)) {
			modifyAnswer(questionNum);
		}
	}

	// Modify a short answer test question's character limit based on user input
	@Override
	public void modifyCharacterLimit(int questionNum, Survey survey) {
		super.modifyCharacterLimit(questionNum, survey);
		if (test.getQuestion(questionNum) instanceof ShortAnswer) {
			modifyAnswer(questionNum);
		}
	}

	// Modify the correct answer to a test question based on user input
	public void modifyAnswer(int questionNum) {
		System.out.println("\nEnter the new correct answer(s):");
		ArrayList<String> newAnswers = promptForAnswer(questionNum, test);

		Question question = test.getQuestion(questionNum);
		if (question instanceof Essay && !(question instanceof ShortAnswer)) {
			ArrayList<String> newEssayAnswers = new ArrayList<>();
			newEssayAnswers.add("essay");
			newEssayAnswers.addAll(newAnswers);
			test.modifyAnswerKey(questionNum, newEssayAnswers);
			test.modifyAnswerKey(questionNum, newAnswers);
		} else {
			test.modifyAnswerKey(questionNum, newAnswers);
		}
	}

	// Tabulate and display the responses for the survey
	@Override
	public void tabulate() {
		if (test == null) {
			System.out.println("\nYou must have a test loaded in order to tabulate it.");
		} else {
			test.tabulate(ResponseCorrectAnswer.getTestPath());
		}
	}

	// Grade any test
	public void grade() {
		ResponseCorrectAnswer response = ResponseCorrectAnswer.selectTestResponse();
		Test testToBeGraded = Test.getTest(response.getName());
		response.calculateGrade(testToBeGraded.getAnswerKey());
	}
}
