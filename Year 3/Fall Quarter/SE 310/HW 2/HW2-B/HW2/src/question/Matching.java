package question;

import java.util.ArrayList;

public class Matching extends Question {
	private static final long serialVersionUID = 6058187434157367283L;
	private final ArrayList<String> choicesListOne;
	private final ArrayList<String> choicesListTwo;

	// Constructor
	public Matching(String prompt) {
		super(prompt);
		this.choicesListOne = new ArrayList<>();
		this.choicesListTwo = new ArrayList<>();
	}

	// Display the question
	@Override
	public void displayQuestion() {
		System.out.println(getPrompt());

		int maxLength = 0;
		for (String choice : getListOneChoices()) {
			if (choice.length() > maxLength) {
				maxLength = choice.length();
			}
		}
		int columnWidth = maxLength + 7;

		for (int i = 0; i < getNumberOfChoices(); i++) {
			char j = (char) ('A' + i);
			System.out.printf("%c) %-" + columnWidth + "s", j, getListOneChoices().get(i));
			System.out.printf("%d) %-" + columnWidth + "s%n", i + 1, getListTwoChoices().get(i));
		}
	}

	// Set answer count
	@Override
	public void setAnswerCount(int num) {
		this.answerCount = 1;
	}

	// Add choices to list one or list two
	public void addListOneChoice(String choice) {
		getListOneChoices().add(choice);
	}

	public void addListTwoChoice(String choice) {
		getListTwoChoices().add(choice);
	}

	// Modify choices in list one or list two
	public void modifyListOneChoice(String choice, int index) {
		getListOneChoices().set(index, choice);
	}

	public void modifyListTwoChoice(String choice, int index) {
		getListTwoChoices().set(index, choice);
	}

	// Getters
	public ArrayList<String> getListOneChoices() {
		return this.choicesListOne;
	}

	public ArrayList<String> getListTwoChoices() {
		return this.choicesListTwo;
	}

	public int getNumberOfChoices() {
		return getListOneChoices().size();
	}
}
