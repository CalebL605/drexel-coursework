package responseValidator;

public class ShortAnswerValidator implements ResponseValidator {
	private final int characterLimit;

	// Constructor
	public ShortAnswerValidator(int characterLimit) {
		this.characterLimit = characterLimit;
	}

	// Validate input responses for short answer questions, nothing to validate for
	// essay
	@Override
	public boolean validate(String response) {
		if (response.length() <= characterLimit) {
			return true;
		} else {
			System.out.print("\nOver the character limit.");
			return false;
		}
	}
}
