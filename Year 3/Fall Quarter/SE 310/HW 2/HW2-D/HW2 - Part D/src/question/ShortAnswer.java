package question;

public class ShortAnswer extends Essay {
	private static final long serialVersionUID = -6016831815157953708L;
	private int characterLimit;

	// Constructor
	public ShortAnswer(String prompt, int characterLimit) {
		super(prompt);
		this.characterLimit = characterLimit;
	}

	// Display the question
	@Override
	public void displayQuestion() {
		System.out.println(getPrompt());
		if (getAnswerCount() > 1) {
			System.out.println("Give up to " + getAnswerCount() + " answers. Return to escape.");
			System.out.println("Character limit per answer: " + getCharacterLimit());
		} else {
			System.out.println("Character limit: " + getCharacterLimit());
		}
	}

	// Modify character limit for answer
	public void modifyCharacterLimit(int characterLimit) {
		this.characterLimit = characterLimit;
	}

	// Getter
	public int getCharacterLimit() {
		return this.characterLimit;
	}
}
