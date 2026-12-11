import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

import utils.FileUtils;
import utils.Input;
import utils.SerializationHelper;

public class ResponseCorrectAnswer implements Serializable {
	private static final long serialVersionUID = -767182056072528614L;
	private static final String surveyPath = "serialSave" + File.separator + "Survey Response" + File.separator;
	private static final String testPath = "serialSave" + File.separator + "Test Response" + File.separator;
	private final String name;
	private final String responder;
	private final ArrayList<ArrayList<String>> responses;

	// Constructor
	public ResponseCorrectAnswer(String name, String responder) {
		this.name = name;
		this.responder = responder;
		this.responses = new ArrayList<>();
	}

	// Serialize response into save file
	public static void serialize(ResponseCorrectAnswer response, String type) {
		String regex = "[<:>\"/\\\\|?*]+";
		String name = response.getName().replaceAll(regex, "");
		String responderName = response.getResponder().replaceAll(regex, "");

		String dirPath;
		if (type.equals("survey")) {
			dirPath = surveyPath + name + File.separator;
		} else {
			dirPath = testPath + name + File.separator;
		}

		String fileName = name + " - " + responderName;
		SerializationHelper.serialize(ResponseCorrectAnswer.class, response, dirPath, fileName);
	}

	// Calls SerializationHelper to do the rest of the deserialization
	public static ResponseCorrectAnswer deserialize(String path) {
		return SerializationHelper.deserialize(ResponseCorrectAnswer.class, path);
	}

	// Deserialize all responses from save files
	public static ArrayList<ResponseCorrectAnswer> deserializeAll(String dirPath) {
		ArrayList<String> allFilePathsInDir = FileUtils.getAllFilePathsInDir(dirPath);
		ArrayList<ResponseCorrectAnswer> allResponses = new ArrayList<>();
		for (String filePath : allFilePathsInDir) {
			allResponses.add(deserialize(filePath));
		}
		return allResponses;
	}

	// Select test response from save files
	public static ResponseCorrectAnswer selectTestResponse() {
		String selectedDir = FileUtils.listAndPickDirFromDir(testPath, "\nSelect an existing test to grade:");
		String selectedResponse = FileUtils.listAndPickFileFromDir(selectedDir, "\nSelect an existing response set:");
		return deserialize(selectedResponse);
	}

	// Tabulate responses
	public static ArrayList<HashMap<String, Integer>> tabulateResponses(ArrayList<ResponseCorrectAnswer> responses) {
		ArrayList<HashMap<String, Integer>> responseGroups = new ArrayList<>();

		for (ResponseCorrectAnswer response : responses) {
			for (int i = 0; i < response.getResponses().size(); i++) {
				if (responseGroups.size() <= i) {
					responseGroups.add(new HashMap<>());
				}

				for (String questionResponse : response.getResponse(i)) {
					questionResponse = Input.sortMatching(questionResponse);

					if (responseGroups.get(i).containsKey(questionResponse)) {
						responseGroups.get(i).replace(questionResponse,
								responseGroups.get(i).get(questionResponse) + 1);
					} else {
						responseGroups.get(i).put(questionResponse, 1);
					}
				}
			}
		}

		return responseGroups;
	}

	// Gets survey response path
	public static String getSurveyPath() {
		return surveyPath;
	}

	// Gets test response path
	public static String getTestPath() {
		return testPath;
	}

	// Stores the response of a question
	public void storeResponse(ArrayList<String> questionResponse) {
		responses.add(questionResponse);
	}

	// Compare response to answer to grade responses
	public void calculateGrade(ResponseCorrectAnswer answerKey) {
		if (!answerKey.getResponder().equals("Answer Key")) {
			System.out.println("\nUnable to grade, not the answer key.");
			return;
		}

		int wrongAnswerCount = 0;
		int essayCount = 0;
		int questionCount = this.getResponses().size();

		for (int i = 0; i < questionCount; i++) {
			ArrayList<String> response = new ArrayList<>(this.getResponse(i));
			ArrayList<String> answer = new ArrayList<>(answerKey.getResponse(i));

			if (answer.get(0).equals("essay")) {
				essayCount += 1;
				continue;
			} else if (response.size() != answer.size()) {
				wrongAnswerCount += 1;
				continue;
			}

			for (int j = 0; j < response.size(); j++) {
				response.set(j, Input.sortMatching(response.get(j)));
				answer.set(j, Input.sortMatching(answer.get(j)));
			}

			Collections.sort(response);
			Collections.sort(answer);

			for (int j = 0; j < response.size(); j++) {
				if (!response.get(j).equals(answer.get(j))) {
					wrongAnswerCount += 1;
					break;
				}
			}
		}

		float weight = (float) 100 / questionCount;
		float autoGradedPoints = weight * (questionCount - essayCount);
		float score = weight * (questionCount - wrongAnswerCount - essayCount);

		System.out.printf("\nYou received an %.2f on the test.\n", score);
		if (essayCount > 0) {
			System.out.printf("The test was worth 100 points, but only %.2f of those points could be auto graded "
					+ "because there was %d essay question(s).\n", autoGradedPoints, essayCount);
		}
	}

	// Getters
	public String getName() {
		return this.name;
	}

	public String getResponder() {
		return this.responder;
	}

	public ArrayList<ArrayList<String>> getResponses() {
		return this.responses;
	}

	public ArrayList<String> getResponse(int index) {
		return getResponses().get(index);
	}
}
