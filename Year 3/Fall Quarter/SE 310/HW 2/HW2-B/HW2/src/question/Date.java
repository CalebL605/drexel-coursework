package question;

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
		System.out.println("A date should be entered in the following format: " + getDateFormat().toUpperCase());
	}

	// Set answer count
	@Override
	public void setAnswerCount(int num) {
		this.answerCount = num;
	}

	// Getter
	public String getDateFormat() {
		return dateFormat;
	}
}
