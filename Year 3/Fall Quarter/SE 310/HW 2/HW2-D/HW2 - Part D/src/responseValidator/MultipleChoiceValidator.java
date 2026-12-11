package responseValidator;

import utils.Validation;

public class MultipleChoiceValidator implements ResponseValidator {
	private final int validNumOfChoices;

	// Constructor
	public MultipleChoiceValidator(int validNumOfChoices) {
		this.validNumOfChoices = validNumOfChoices;
	}

	// Validate input responses for Multiple-Choice and True/False questions
	@Override
	public boolean validate(String response) {
		if (response == null || response.length() != 1) {
			System.out.print("\nInvalid input, enter a letter.");
			return false;
		}

		char endLetter = (char) ('A' + validNumOfChoices - 1);
		if (Validation.isCharBetweenInclusive('A', endLetter, response.charAt(0))) {
			return true;
		} else {
			System.out.print("\nInvalid choice, enter a letter between A - " + endLetter + ".");
			return false;
		}
	}

	// Format response to upper case
	@Override
	public String format(String response) {
		return response.toUpperCase();
	}
}
