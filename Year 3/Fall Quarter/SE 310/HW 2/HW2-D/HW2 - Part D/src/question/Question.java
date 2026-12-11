package question;

import java.io.Serializable;
import java.util.HashMap;

public abstract class Question implements Serializable {
	private static final long serialVersionUID = 6508303431817286878L;
	protected String prompt;
	protected int answerCount;

	// Constructor
	protected Question(String prompt) {
		this.prompt = prompt;
		this.answerCount = 1;
	}

	// Display the question
	public abstract void displayQuestion();

	// Modify the prompt
	public void modifyPrompt(String prompt) {
		this.prompt = prompt;
	}

	// Display the unique tabulation for each question
	public abstract void displayTabulation(HashMap<String, Integer> responseGroups);

	// Getters
	public String getPrompt() {
		return this.prompt;
	}

	public int getAnswerCount() {
		return this.answerCount;
	}

	// Set the answer count
	public abstract void setAnswerCount(int num);

}
