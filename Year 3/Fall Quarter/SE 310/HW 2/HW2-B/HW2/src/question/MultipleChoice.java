package question;

import java.util.ArrayList;

public class MultipleChoice extends Question {
	private static final long serialVersionUID = -1239310118599654411L;
	private final ArrayList<String> choices;

	// Constructor
	public MultipleChoice(String prompt) {
		super(prompt);
		this.choices = new ArrayList<>();
	}

	// Display the question
	@Override
	public void displayQuestion() {
		System.out.println(getPrompt());

		if (getAnswerCount() > 1) {
			System.out.println("Select up to " + getAnswerCount() + " choices. Return to escape.");
		}

		for (int i = 0; i < getChoices().size(); i++) {
			char j = (char) ('A' + i);
			System.out.println(j + ") " + getChoices().get(i));
		}
	}

	// Set answer count
	@Override
	public void setAnswerCount(int num) {
		this.answerCount = num;
	}

	// Add choice
	public void addChoice(String choice) {
		getChoices().add(choice);
	}

	// Modify one of the choices
	public void modifyChoice(String choice, int index) {
		getChoices().set(index, choice);
	}

	// Getter
	public ArrayList<String> getChoices() {
		return this.choices;
	}

	public int getNumberOfChoices() {
		return getChoices().size();
	}
}
