package question;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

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

		for (int i = 0; i < getNumberOfChoices(); i++) {
			char option = (char) ('A' + i);
			System.out.println(option + ") " + getChoice(i));
		}
	}

	// Display multiple-choice tabulation
	@Override
	public void displayTabulation(HashMap<String, Integer> responseGroups) {
		System.out.println("\n" + getPrompt());

		for (int i = 0; i < getNumberOfChoices(); i++) {
			String option = String.valueOf((char) ('A' + i));
			responseGroups.putIfAbsent(option, 0);
		}

		TreeMap<String, Integer> sortedResponseGroups = new TreeMap<>(responseGroups);
		sortedResponseGroups.forEach((key, value) -> System.out.println(key + " : " + value));
		System.out.println();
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

	public String getChoice(int num) {
		return getChoices().get(num);
	}

	public int getNumberOfChoices() {
		return getChoices().size();
	}
}
