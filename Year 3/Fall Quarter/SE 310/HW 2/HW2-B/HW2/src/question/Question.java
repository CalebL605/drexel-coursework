package question;

import java.io.Serializable;

public abstract class Question implements Serializable {
	private static final long serialVersionUID = 6508303431817286878L;
	protected String prompt;
	protected int answerCount;

	// Constructor
	public Question(String prompt) {
		this.prompt = prompt;
		this.answerCount = 1;
	}

	// Display the question
	public abstract void displayQuestion();

	// Modify the prompt
	public void modifyPrompt(String prompt) {
		this.prompt = prompt;
	}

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
