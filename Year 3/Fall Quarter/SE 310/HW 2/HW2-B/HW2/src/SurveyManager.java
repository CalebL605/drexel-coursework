import java.util.ArrayList;
import java.util.Scanner;

import question.*;
import responseValidator.*;
import utils.Input;
import utils.Validation;

// The class that performs the magic
public class SurveyManager {
	private final Scanner scan;
	private Survey survey;

	// Constructor
	public SurveyManager() {
		scan = new Scanner(System.in);
	}

	// Display the survey menu and executes the command
	public void displaySurveyMenu() {
		int command = 0;
		while (command != 7) {
			System.out.println("\n1) Create a new survey");
			System.out.println("2) Display an existing survey");
			System.out.println("3) Load an existing survey");
			System.out.println("4) Save the current survey");
			System.out.println("5) Take the current survey");
			System.out.println("6) Modify the current survey");
			System.out.println("7) Quit");

			command = Input.readIntInRange(1, 7);

			if (command == 1) {
				createSurvey();
			} else if (command == 2) {
				displaySurvey();
			} else if (command == 3) {
				loadSurvey();
			} else if (command == 4) {
				saveSurvey();
			} else if (command == 5) {
				takeSurvey();
			} else if (command == 6) {
				modifySurvey();
			}
		}
	}

	// Creates a new survey
	public void createSurvey() {
		System.out.println("\nEnter the name for your survey: ");
		survey = new Survey(scan.nextLine());
		displayCreateSurveyMenu();
	}

	// Displays the survey creation menu and executes command
	public void displayCreateSurveyMenu() {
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

	// Creates a new question based on user input
	public void createQuestion(String type) {
		System.out.println("\nEnter the prompt for your " + type + " question:");
		String prompt = scan.nextLine();

		if (type.equals("short answer")) {
			int charLimit = Input.readInt("\nEnter the character limit for your " + type + " question:");
			survey.createQuestion(prompt, charLimit);
		} else {
			survey.createQuestion(type, prompt);

			if (type.equals("multiple-choice")) {
				int choiceNum = Input.readInt("\nEnter the number of choices for your " + type + " question:");
				for (int i = 0; i < choiceNum; i++) {
					System.out.println("\nEnter choice #" + (i + 1) + ":");
					survey.addChoice(survey.getNumOfQuestions() - 1, scan.nextLine());
				}
			} else if (type.equals("matching")) {
				int choiceNum = Input.readInt("\nEnter the number of choices for your " + type + " question:");
				for (int i = 0; i < choiceNum; i++) {
					System.out.println("\nEnter choice #" + (i + 1) + " for the first column:");
					survey.addChoice(survey.getNumOfQuestions() - 1, scan.nextLine(), 1);
				}
				for (int i = 0; i < choiceNum; i++) {
					System.out.println("\nEnter choice #" + (i + 1) + " for the second column:");
					survey.addChoice(survey.getNumOfQuestions() - 1, scan.nextLine(), 2);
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
				int answerCount = Input
						.readInt("\nEnter the number of answers allowed for your " + type + " question:");
				survey.setAnswerCount(survey.getNumOfQuestions() - 1, answerCount);
			}
		}
	}

	// Displays the survey
	public void displaySurvey() {
		if (survey == null) {
			System.out.println("\nYou must have a survey loaded in order to display it.");
		} else {
			survey.displaySurvey();
		}
	}

	// Loads a survey from the save files
	public void loadSurvey() {
		try {
			System.out.println();
			survey = Survey.deserialize();
			System.out.println("\n\"" + survey.getSurveyName() + "\" has been loaded!");
		} catch (Exception e) {
			System.out.println("You must have a survey saved!");
		}
	}

	// Save a survey to the save directory
	public void saveSurvey() {
		if (survey == null) {
			System.out.println("\nYou must have a survey loaded in order to save it.");
		} else {
			try {
				Survey.serialize(survey);
				System.out.println("\n\"" + survey.getSurveyName() + "\" has been saved!");
			} catch (Exception e) {
				System.out.println("\nSomething went wrong, try again later.");
			}
		}
	}

	// Allows users to take a survey and store their responses
	public void takeSurvey() {
		if (survey == null) {
			System.out.println("\nYou must have a survey loaded in order to take it.");
			return;
		}

		System.out.println("\nStarting survey: " + survey.getSurveyName());
		System.out.print("Enter your name: ");
		String responder = scan.nextLine();
		Response surveyResponse = new Response(survey.getSurveyName(), responder);

		for (int i = 0; i < survey.getNumOfQuestions(); i++) {
			Question question = survey.getQuestion(i);
			ResponseValidator responseValidator = getValidatorForQuestion(question);
			ArrayList<String> questionResponse = new ArrayList<>();

			survey.displayQuestion(i);

			int count = 1;
			int answerCount = survey.getQuestion(i).getAnswerCount();
			while (count <= answerCount) {
				if (answerCount > 1) {
					System.out.print(count + ") ");
				}

				String response = scan.nextLine();

				if (count > 1 && response.equals("")) {
					break;
				}

				if (responseValidator == null || responseValidator.validate(response)) {
					questionResponse.add(response);
					count++;
				} else {
					System.out.println(" Please try again:");
				}
			}

			surveyResponse.storeResponse(questionResponse);
		}

		Response.serialize(surveyResponse);
		System.out.println("\nSurvey completed. Your responses have been saved.");
	}

	// Gets the right validator to validate the user response for each question
	private ResponseValidator getValidatorForQuestion(Question question) {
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

	// Safely call the survey modification menu
	public void modifySurvey() {
		if (survey == null) {
			System.out.println("\nYou must have a survey loaded in order to modify it.");
		} else {
			displayModifySurveyMenu();
		}
	}

	// Display the survey modification menu and execute command
	public void displayModifySurveyMenu() {
		int command = 0;
		while (command != 5) {
			System.out.println("\n1) Modify the name of the survey");
			System.out.println("2) Add questions to the survey");
			System.out.println("3) Modify a question");
			System.out.println("4) Delete a question");
			System.out.println("5) Return to the previous menu");

			command = Input.readIntInRange(1, 5);

			if (command == 1) {
				System.out.println("\nEnter a new name:");
				survey.modifySurveyName(scan.nextLine());
			} else if (command == 2) {
				displayCreateSurveyMenu();
			} else if (command == 3) {
				displayModifyQuestionMenu();
			} else if (command == 4) {
				deleteQuestion();
			}
		}
	}

	// Display the question modification menu and execute command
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
				survey.modifyPrompt(questionNum, scan.nextLine());
			} else if (command == 2) {
				modifyChoice(questionNum);
			} else if (command == 3) {
				modifyAnswerCount(questionNum);
			} else if (command == 4) {
				modifyCharacterLimit(survey.getQuestion(questionNum));
			}
		}
	}

	// Modifies the choices of a multiple-choice or matching question based on user
	// input
	public void modifyChoice(int questionNum) {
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
			String newChoice = scan.nextLine();
			survey.modifyChoice(questionNum, newChoice, choiceIndex);
		} else if (question instanceof Matching) {
			System.out.println("\nEnter the letter/number of the choice you want to modify:");
			String input = scan.nextLine();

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
			String newChoice = scan.nextLine();
			survey.modifyChoice(questionNum, newChoice, choiceIndex, column);
		}
	}

	// Modify a question's answer count based on user input
	public void modifyAnswerCount(int questionNum) {
		Question question = survey.getQuestion(questionNum);

		if (question instanceof TrueFalse || question instanceof Matching) {
			System.out.println("\nThis option cannot be selected for this question.");
			return;
		}

		int newAnswerCount;
		if (question instanceof MultipleChoice) {
			System.out.println("\nEnter the new number of answers:");
			newAnswerCount = Input.readIntInRange(1, ((MultipleChoice) question).getNumberOfChoices());
		} else {
			newAnswerCount = Input.readInt("\nEnter the new number of answers allowed:");
		}
		survey.setAnswerCount(questionNum, newAnswerCount);
	}

	// Modify a question's character limit based on user input
	public void modifyCharacterLimit(Question question) {
		if (question instanceof ShortAnswer) {
			int newCharacterLimit = Input.readInt("\nEnter the new character limit:");
			((ShortAnswer) question).modifyCharacterLimit(newCharacterLimit);
		} else {
			System.out.println("\nThis option cannot be selected for this question.");
		}

	}

	// Delete a question from the survey with a safety step in case of accidents
	public void deleteQuestion() {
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
}
