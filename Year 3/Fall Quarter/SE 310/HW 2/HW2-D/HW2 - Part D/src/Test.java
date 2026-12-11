import java.io.File;
import java.util.ArrayList;

import question.Essay;
import question.Question;
import question.ShortAnswer;
import utils.FileUtils;
import utils.SerializationHelper;

public class Test extends Survey {
	private static final long serialVersionUID = -8031961496991371095L;
	private static final String basePath = "serialSave" + File.separator + "Test" + File.separator;
	private final ResponseCorrectAnswer answerKey;

	public Test(String testName) {
		super(testName);
		answerKey = new ResponseCorrectAnswer(testName, "Answer Key");
	}

	// Serialize survey into save file
	public static void serialize(Test test) {
		String regex = "[<:>\"/\\\\|?*]+";
		String testName = test.getName().replaceAll(regex, "");
		SerializationHelper.serialize(Test.class, test, basePath, testName);
	}

	// Deserialize test from save files
	public static Test deserialize() {
		String selectedTest = FileUtils.listAndPickFileFromDir(basePath, "Please select a test to load: ");
		return deserialize(selectedTest);
	}

	// Calls the SerializationHelper to finish the rest of the deserialization
	public static Test deserialize(String path) {
		return SerializationHelper.deserialize(Test.class, path);
	}

	// Get the test from the name
	public static Test getTest(String testName) {
		String regex = "[<:>\"/\\\\|?*]+";
		String fileName = testName.replaceAll(regex, "");
		String testPath = basePath + fileName + File.separator;
		return deserialize(testPath);
	}

	// Display the test without answers
	@Override
	public void display() {
		System.out.println("\nTest: " + getName());

		for (int i = 0; i < getNumOfQuestions(); i++) {
			displayQuestion(i);
		}
	}

	// Display the test with answers
	public void displayWithAnswers() {
		System.out.println("\nTest: " + getName());

		for (int i = 0; i < getNumOfQuestions(); i++) {
			displayQuestionWithAnswer(i);

		}
	}

	// Display a single question with answer
	public void displayQuestionWithAnswer(int index) {
		System.out.print("\n" + (index + 1) + ") ");

		Question question = getQuestion(index);
		question.displayQuestion();

		System.out.print("Correct answer(s): ");
		if (question instanceof Essay && !(question instanceof ShortAnswer)) {
			System.out.println();
			String[] answers = new String[getAnswerKey().getResponse(index).size() - 1];
			for (int j = 1; j < getAnswerKey().getResponse(index).size(); j++) {
				String answer = getAnswerKey().getResponse(index).get(j);
				answers[j - 1] = answer;
			}
			System.out.println(String.join("\n", answers));
		} else {
			String[] answers = new String[getAnswerKey().getResponse(index).size()];
			for (int j = 0; j < getAnswerKey().getResponse(index).size(); j++) {
				String answer = getAnswerKey().getResponse(index).get(j);
				answers[j] = answer;
			}
			System.out.println(String.join(", ", answers));
		}
	}

	// Store test answers
	public void storeQuestionAnswers(ArrayList<String> questionAnswers) {
		getAnswerKey().storeResponse(questionAnswers);
	}

	// Modify test answers
	public void modifyAnswerKey(int answerNum, ArrayList<String> newAnswers) {
		getAnswerKey().getResponses().set(answerNum, newAnswers);
	}

	// Delete a question and its answers
	@Override
	public void deleteQuestion(int num) {
		super.deleteQuestion(num);
		getAnswerKey().getResponses().remove(num);
	}

	// Getters
	public ResponseCorrectAnswer getAnswerKey() {
		return this.answerKey;
	}
}
