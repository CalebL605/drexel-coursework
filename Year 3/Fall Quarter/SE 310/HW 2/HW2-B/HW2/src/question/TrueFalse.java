package question;

public class TrueFalse extends MultipleChoice {
	private static final long serialVersionUID = 4232051537907919433L;

	// Constructor
	public TrueFalse(String prompt) {
		super(prompt);
		addChoice("True");
		addChoice("False");
	}

	// Set answer count
	@Override
	public void setAnswerCount(int num) {
		this.answerCount = 1;
	}
}
