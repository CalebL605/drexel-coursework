package question;

import java.util.HashMap;
import java.util.Map;

public class Date extends Question {
	private static final long serialVersionUID = 2117498380049029099L;
	private final String dateFormat;

	// Constructor
	public Date(String prompt) {
		super(prompt);
		this.dateFormat = "MM-dd-yyyy";
	}

	// Display the question
	@Override
	public void displayQuestion() {
		System.out.println(getPrompt());
		if (getAnswerCount() > 1) {
			System.out.println("Give up to " + getAnswerCount() + " answers. Return to escape.");
		}
		System.out.println("A date should be entered in the following format: " + getDateFormat().toUpperCase());
	}

	// Set answer count
	@Override
	public void setAnswerCount(int num) {
		this.answerCount = num;
	}

	// Display date tabulation
	@Override
	public void displayTabulation(HashMap<String, Integer> responseGroups) {
		System.out.println("\n" + getPrompt() + "\n");
		responseGroups.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
				.forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
		System.out.println();
	}

	// Getter
	public String getDateFormat() {
		return dateFormat;
	}
}
