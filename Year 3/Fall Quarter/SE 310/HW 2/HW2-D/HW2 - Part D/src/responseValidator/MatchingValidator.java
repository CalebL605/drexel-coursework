package responseValidator;

import java.util.regex.Pattern;

import utils.Input;
import utils.Validation;

public class MatchingValidator implements ResponseValidator {
	private static final Pattern VALID_FORMAT = Pattern.compile("^[a-zA-Z]-\\d(,\\s*[a-zA-Z]-\\d)*$");
	private final int maxChoice;

	// Constructor
	public MatchingValidator(int maxChoice) {
		this.maxChoice = maxChoice;
	}

	// Validate input responses for matching questions
	@Override
	public boolean validate(String response) {
		if (!VALID_FORMAT.matcher(response.trim()).matches()) {
			System.out.print("\nExpected format: A-1, B-2, ...");
			return false;
		}

		String[] matches = response.split(",\\s*");

		if (matches.length != maxChoice) {
			System.out.print("\nInvalid number of matches.");
			return false;
		}

		char maxLetterChoice = (char) ('A' + maxChoice - 1);

		for (String match : matches) {
			String[] parts = match.split("-");
			char letter = parts[0].charAt(0);
			String number = parts[1];

			if (!Validation.isCharBetweenInclusive('A', maxLetterChoice, letter)
					|| !Validation.isIntBetweenInclusive(1, maxChoice, number)) {
				System.out.print("\nInvalid choice selected.");
				return false;
			}
		}

		return true;
	}

	// Format response to upper case
	@Override
	public String format(String response) {
		return Input.sortMatching(response.toUpperCase());
	}
}
