package question;

import java.util.HashMap;

public class TrueFalse extends MultipleChoice {
	private static final long serialVersionUID = 4232051537907919433L;

	// Constructor
	public TrueFalse(String prompt) {
		super(prompt);
		addChoice("True");
		addChoice("False");
	}

	// Display true/false tabulation
	@Override
	public void displayTabulation(HashMap<String, Integer> responseGroups) {
		System.out.println("\n" + getPrompt());

		int trueCount = responseGroups.getOrDefault("A", 0);
		int falseCount = responseGroups.getOrDefault("B", 0);

		System.out.println("True : " + trueCount);
		System.out.println("False : " + falseCount);
		System.out.println();
	}

	// Set answer count
	@Override
	public void setAnswerCount(int num) {
		this.answerCount = 1;
	}
}
