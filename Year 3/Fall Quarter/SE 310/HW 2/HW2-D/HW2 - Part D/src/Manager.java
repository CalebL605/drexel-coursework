import java.util.ArrayList;
import java.util.Scanner;

import question.*;
import responseValidator.*;
import utils.Input;
import utils.Validation;

public abstract class Manager {
	public static Scanner scan = new Scanner(System.in);

	// Display menu
	public abstract void displayMenu();

	// Create command
	public abstract void create();

	// Displays the survey creation menu and executes command
	public void displayCreateMenu() {
		int command = 0;
		while (command != 7) {
			System.out.println("\n1) Add a new true/false question");
			System.out.println("2) Add a new multiple-choice question");
			System.out.println("3) Add a new short answer question");
			System.out.println("4) Add a new essay question");
			System.out.println("5) Add a new date question");
			System.out.println("6) Add a new matching question");
			System.out.println("7) Return to the previous menu");

			command = Input.readIntInRange(1, 7);

			if (command == 1) {
				createQuestion("true/false");
			} else if (command == 2) {
				createQuestion("multiple-choice");
			} else if (command == 3) {
				createQuestion("short answer");
			} else if (command == 4) {
				createQuestion("essay");
			} else if (command == 5) {
				createQuestion("date");
			} else if (command == 6) {
				createQuestion("matching");
			}
		}
	}

	// Create question
	public abstract void createQuestion(String type);

	// Create question helper
	public void createQuestionHelper(String type, Survey survey) {
		System.out.println("\nEnter the prompt for your " + type + " question:");
		String prompt = scan.nextLine().trim();

		if (type.equals("short answer")) {
			System.out.println("\nEnter the character limit for your " + type + " question:");
			int charLimit = Input.readIntInRange(1, 200);
			survey.createQuestion(prompt, charLimit);
		} else {
			survey.createQuestion(type, prompt);

			if (type.equals("multiple-choice")) {
				System.out.println("\nEnter the number of choices for your " + type + " question:");
				int choiceNum = Input.readIntInRange(1, 20);
				for (int i = 0; i < choiceNum; i++) {
					System.out.println("\nEnter choice #" + (i + 1) + ":");
					survey.addChoice(survey.getNumOfQuestions() - 1, scan.nextLine().trim());
				}
			} else if (type.equals("matching")) {
				System.out.println("\nEnter the number of choices for your " + type + " question:");
				int choiceNum = Input.readIntInRange(1, 20);
				for (int i = 0; i < choiceNum; i++) {
					System.out.println("\nEnter choice #" + (i + 1) + " for the first column:");
					survey.addChoice(survey.getNumOfQuestions() - 1, scan.nextLine().trim(), 1);
				}
				for (int i = 0; i < choiceNum; i++) {
					System.out.println("\nEnter choice #" + (i + 1) + " for the second column:");
					survey.addChoice(survey.getNumOfQuestions() - 1, scan.nextLine().trim(), 2);
				}
			}
		}

		if (!type.equals("true/false") && !type.equals("matching")) {
			if (type.equals("multiple-choice")) {
				System.out.println("\nEnter the number of answers allowed for your " + type + " question:");
				int maxNumOfAnswers = ((MultipleChoice) survey.getQuestion(survey.getNumOfQuestions() - 1))
						.getNumberOfChoices();
				int answerCount = Input.readIntInRange(1, maxNumOfAnswers);
				survey.setAnswerCount(survey.getNumOfQuestions() - 1, answerCount);
			} else {
				System.out.println("\nEnter the number of answers allowed for your " + type + " question:");
				int answerCount = Input.readIntInRange(1, 20);
				survey.setAnswerCount(survey.getNumOfQuestions() - 1, answerCount);
			}
		}
	}

	// Display command
	public abstract void display();

	// Load command
	public abstract void load();

	// Save command
	public abstract void save();

	// Take command
	public abstract void take();

	// Prompt and stores responses
	public void takeResponses(Survey survey, String type) {
		System.out.print("Enter your name: ");
		String responder = scan.nextLine().trim();
		ResponseCorrectAnswer response = new ResponseCorrectAnswer(survey.getName(), responder);

		for (int i = 0; i < survey.getNumOfQuestions(); i++) {
			survey.displayQuestion(i);
			ArrayList<String> questionResponses = promptForAnswer(i, survey);
			response.storeResponse(questionResponses);
		}

		ResponseCorrectAnswer.serialize(response, type);
	}

	// Prompts and validate user response
	public ArrayList<String> promptForAnswer(int questionNum, Survey survey) {
		Question question = survey.getQuestion(questionNum);
		ResponseValidator responseValidator = getValidatorForQuestion(question);
		ArrayList<String> questionResponse = new ArrayList<>();

		int count = 1;
		int answerCount = survey.getQuestion(questionNum).getAnswerCount();
		while (count <= answerCount) {
			if (answerCount > 1) {
				System.out.print(count + ") ");
			}

			String input = scan.nextLine().trim();

			if (count > 1 && input.equals("")) {
				break;
			}

			if (responseValidator == null) {
				questionResponse.add(input);
				count++;
			} else if (responseValidator.validate(input)) {
				String processedInput = responseValidator.format(input);
				questionResponse.add(processedInput);
				count++;
			} else {
				System.out.println(" Please try again:");
			}
		}

		return questionResponse;
	}

	// Gets the right validator to validate the user response for each question
	public ResponseValidator getValidatorForQuestion(Question question) {
		if (question instanceof MultipleChoice) {
			return new MultipleChoiceValidator(((MultipleChoice) question).getNumberOfChoices());
		} else if (question instanceof ShortAnswer) {
			return new ShortAnswerValidator(((ShortAnswer) question).getCharacterLimit());
		} else if (question instanceof Matching) {
			return new MatchingValidator(((Matching) question).getNumberOfChoices());
		} else if (question instanceof Date) {
			return new DateValidator(((Date) question).getDateFormat());
		} else {
			return null;
		}
	}

	// Modify command
	public abstract void modify();

	// Display the modification menu and execute command
	public void displayModifyMenu(Survey survey) {
		int command = 0;
		while (command != 5) {
			System.out.println("\n1) Modify the name");
			System.out.println("2) Add new questions");
			System.out.println("3) Modify a question");
			System.out.println("4) Delete a question");
			System.out.println("5) Return to the previous menu");

			command = Input.readIntInRange(1, 5);

			if (command == 1) {
				System.out.println("\nEnter a new name:");
				survey.modifyName(scan.nextLine().trim());
			} else if (command == 2) {
				displayCreateMenu();
			} else if (command == 3) {
				displayModifyQuestionMenu();
			} else if (command == 4) {
				deleteQuestion(survey);
			}
		}
	}

	// Display the question modification menu and execute command
	public abstract void displayModifyQuestionMenu();

	// Modifies the choices of a multiple-choice or matching question based on input
	public void modifyChoice(int questionNum, Survey survey) {
		Question question = survey.getQuestion(questionNum);

		if (question instanceof TrueFalse || question instanceof Date || question instanceof Essay) {
			System.out.println("\nThis option cannot be selected for this question.");
		} else if (question instanceof MultipleChoice) {
			System.out.println("\nEnter the letter of the choice you want to modify:");

			char startLetter = 'A';
			char endLetter = (char) (startLetter + ((MultipleChoice) question).getNumberOfChoices() - 1);
			char choiceLetter = Input.readCharInRange(startLetter, endLetter);
			int choiceIndex = choiceLetter - startLetter;

			System.out.println("\nEnter the new value for this choice:");
			String newChoice = scan.nextLine().trim();
			survey.modifyChoice(questionNum, newChoice, choiceIndex);
		} else if (question instanceof Matching) {
			System.out.println("\nEnter the letter/number of the choice you want to modify:");
			String input = scan.nextLine().trim();

			int choiceIndex;
			int column;

			if (!Validation.isInt(input)) {
				char startLetter = 'A';
				char endLetter = (char) (startLetter + ((Matching) question).getNumberOfChoices() - 1);
				char choiceLetter;

				if (!Validation.isCharBetweenInclusive(startLetter, endLetter, input.charAt(0))) {
					System.out.println("\nPlease enter a valid letter between " + startLetter + " - " + endLetter);
					choiceLetter = Input.readCharInRange(startLetter, endLetter);
				} else {
					choiceLetter = Character.toUpperCase(input.charAt(0));
				}

				choiceIndex = choiceLetter - 'A';
				column = 1;
			} else {
				int choiceSize = ((Matching) question).getNumberOfChoices();

				if (!Validation.isIntBetweenInclusive(1, choiceSize, input)) {
					System.out.println("\nPlease enter a valid number between 1 - " + choiceSize);
					choiceIndex = Input.readIntInRange(1, choiceSize) - 1;
				} else {
					choiceIndex = Integer.parseInt(input) - 1;
				}

				column = 2;
			}

			System.out.println("\nEnter the new value for this choice:");
			String newChoice = scan.nextLine().trim();
			survey.modifyChoice(questionNum, newChoice, choiceIndex, column);
		}
	}

	// Modify a question's answer count based on user input
	public void modifyAnswerCount(int questionNum, Survey survey) {
		Question question = survey.getQuestion(questionNum);

		if (question instanceof TrueFalse || question instanceof Matching) {
			System.out.println("\nThis option cannot be selected for this question.");
			return;
		}

		System.out.println("\nEnter the new number of answers:");
		int newAnswerCount;
		if (question instanceof MultipleChoice) {
			newAnswerCount = Input.readIntInRange(1, ((MultipleChoice) question).getNumberOfChoices());
		} else {
			newAnswerCount = Input.readIntInRange(1, 20);
		}
		survey.setAnswerCount(questionNum, newAnswerCount);
	}

	// Modify a short answer question's character limit based on user input
	public void modifyCharacterLimit(int questionNum, Survey survey) {
		Question question = survey.getQuestion(questionNum);
		if (question instanceof ShortAnswer) {
			int newCharacterLimit = Input.readInt("\nEnter the new character limit:");
			((ShortAnswer) question).modifyCharacterLimit(newCharacterLimit);
		} else {
			System.out.println("\nThis option cannot be selected for this question.");
		}

	}

	// Delete a survey question with a safety step in case of accidents
	public void deleteQuestion(Survey survey) {
		System.out.println("\nEnter the number of the question you wish to delete:");
		int questionNum = Input.readIntInRange(1, survey.getNumOfQuestions()) - 1;

		System.out.println();
		survey.getQuestion(questionNum).displayQuestion();
		System.out.println("\n1) Yes, I want to delete this question");
		System.out.println("2) No, go back");

		int command = Input.readIntInRange(1, 2);
		if (command == 1) {
			survey.deleteQuestion(questionNum);
		}
	}

	// Tabulate command
	public abstract void tabulate();
}
