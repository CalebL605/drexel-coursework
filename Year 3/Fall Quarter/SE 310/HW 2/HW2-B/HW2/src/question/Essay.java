package question;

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

	// Set answer count
	@Override
	public void setAnswerCount(int num) {
		this.answerCount = num;
	}

}
