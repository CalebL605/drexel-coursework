package responseValidator;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateValidator implements ResponseValidator {
	private final DateTimeFormatter dateFormatter;

	// Constructor
	public DateValidator(String dateFormat) {
		this.dateFormatter = DateTimeFormatter.ofPattern(dateFormat);
	}

	// Validate input responses for date questions
	@Override
	public boolean validate(String response) {
		try {
			LocalDate parsedDate = LocalDate.parse(response.trim(), dateFormatter);
			String formattedInput = parsedDate.format(dateFormatter);

			if (!formattedInput.equals(response.trim())) {
				System.out.print("\nInvalid date.");
				return false;
			}

			return true;
		} catch (DateTimeParseException e) {
			System.out.print("\nInvalid date format. Expecting format: MM-DD-YYYY.");
			return false;
		}
	}

	// Nothing to format
	@Override
	public String format(String response) {
		return response;
	}
}
