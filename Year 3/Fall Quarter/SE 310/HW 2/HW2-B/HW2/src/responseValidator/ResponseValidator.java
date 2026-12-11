package responseValidator;

// Interface to validate user responses
public interface ResponseValidator {
	// the method to validate different types of questions
	boolean validate(String response);
}
