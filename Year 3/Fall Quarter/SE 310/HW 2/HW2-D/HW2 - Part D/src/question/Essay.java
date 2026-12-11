package question;

import java.util.HashMap;
import java.util.Map;

public class Essay extends Question {
	private static final long serialVersionUID = 3967387733469435917L;

	// Constructor
	public Essay(String prompt) {
		super(prompt);
	}

	// Display the question
	@Override
	public void displayQuestion() {
		System.out.println(getPrompt());
		if (getAnswerCount() > 1) {
			System.out.println("Give up to " + getAnswerCount() + " answers. Return to escape.");
		}
	}

	// Display essay tabulation
	@Override
	public void displayTabulation(HashMap<String, Integer> responseGroups) {
		System.out.println("\n" + getPrompt() + "\n");
		responseGroups.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
				.forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
		System.out.println();
	}

	// Set answer count
	@Override
	public void setAnswerCount(int num) {
		this.answerCount = num;
	}

}
