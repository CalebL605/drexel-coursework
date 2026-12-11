import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;

import utils.FileUtils;
import utils.SerializationHelper;

public class Response implements Serializable {
	private static final long serialVersionUID = -767182056072528614L;
	private static final String basePath = "serialSave" + File.separator + "Response" + File.separator;
	private final String surveyName;
	private final String responder;
	private final ArrayList<ArrayList<String>> responses;

	// Constructor
	public Response(String surveyName, String responder) {
		this.surveyName = surveyName;
		this.responder = responder;
		this.responses = new ArrayList<>();
	}

	// Serialize survey into save file
	public static void serialize(Response response) {
		String regex = "[<:>\"/\\\\|?*]+";
		String surveyName = response.getSurveyName().replaceAll(regex, "");
		String responderName = response.getResponder().replaceAll(regex, "");
		String dirPath = basePath + surveyName + File.separator;
		String fileName = surveyName + " - " + responderName;
		SerializationHelper.serialize(Response.class, response, dirPath, fileName);
	}

	// Not used for now, but maybe later in other parts
	// Deserialize survey from save files
	public static Response deserialize() {
		String selectedDir = FileUtils.listAndPickDirFromDir(basePath);
		String selectedResponse = FileUtils.listAndPickFileFromDir(selectedDir);
		return deserialize(selectedResponse);
	}

	// Calls SerializationHelper to do the rest of the deserialization
	public static Response deserialize(String path) {
		return SerializationHelper.deserialize(Response.class, path);
	}

	// Stores the response of a question
	public void storeResponse(ArrayList<String> questionResponse) {
		responses.add(questionResponse);
	}

	// Displays the response of a question
	public void displaySingleResponse(int num) {
		System.out.print("\n" + num + ") ");
		for (String line : getResponse(num - 1)) {
			System.out.print(line + "\n   ");
		}
	}

	// Not used for now, but maybe later in other parts
	// Displays all the responses
	public void displayResponses() {
		System.out.println("\nSurvey: " + getSurveyName());
		System.out.println("Responder: " + getResponder());
		for (int i = 0; i < getResponses().size(); i++) {
			displaySingleResponse(i + 1);
		}
	}

	// Getters
	public String getSurveyName() {
		return this.surveyName;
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
