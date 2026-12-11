package responseValidator;

// Interface to validate user responses
public interface ResponseValidator {
	// the method to validate the responses for questions
	boolean validate(String response);

	// the method to format the responses
	String format(String response);
}
