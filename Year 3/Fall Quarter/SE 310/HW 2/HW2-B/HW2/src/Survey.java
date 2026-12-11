import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;

import question.*;
import utils.FileUtils;
import utils.SerializationHelper;

public class Survey implements Serializable {
	private static final long serialVersionUID = -1995209081222029561L;
	private static final String basePath = "serialSave" + File.separator + "Survey" + File.separator;
	private final ArrayList<Question> questions;
	private String surveyName;

	// Constructor
	public Survey(String surveyName) {
		this.surveyName = surveyName;
		this.questions = new ArrayList<>();
	}

	// Serialize survey into save file
	public static void serialize(Survey survey) {
		String regex = "[<:>\"/\\\\|?*]+";
		String surveyName = survey.getSurveyName().replaceAll(regex, "");
		SerializationHelper.serialize(Survey.class, survey, basePath, surveyName);
	}

	// Deserialize survey from save files
	public static Survey deserialize() {
		String selectedSurvey = FileUtils.listAndPickFileFromDir(basePath);
		return deserialize(selectedSurvey);
	}

	// Calls the SerializationHelper to finish the rest of the deserialization
	public static Survey deserialize(String path) {
		return SerializationHelper.deserialize(Survey.class, path);
	}

	// Display the survey
	public void displaySurvey() {
		System.out.println("\nSurvey: " + getSurveyName());

		for (int i = 0; i < getNumOfQuestions(); i++) {
			displayQuestion(i);
		}
	}

	// Display a single question
	public void displayQuestion(int index) {
		System.out.print("\n" + (index + 1) + ") ");
		getQuestion(index).displayQuestion();
	}

	// Add a question to the survey
	public void addQuestion(Question question) {
		getQuestions().add(question);
	}

	// Add a choice to a multiple choice question
	public void addChoice(int num, String choice) {
		if (getQuestions().get(num) instanceof MultipleChoice) {
			((MultipleChoice) getQuestion(num)).addChoice(choice);
		}
	}

	// Add a choice to a matching question
	public void addChoice(int num, String choice, int lst) {
		if (getQuestions().get(num) instanceof Matching) {
			if (lst == 1) {
				((Matching) getQuestion(num)).addListOneChoice(choice);
			} else if (lst == 2) {
				((Matching) getQuestion(num)).addListTwoChoice(choice);
			}
		}
	}

	// Delete a question
	public void deleteQuestion(int num) {
		getQuestions().remove(num);
	}

	// Create all type of questions except short answers
	public void createQuestion(String type, String prompt) {
		switch (type) {
		case "true/false":
			addQuestion(new TrueFalse(prompt));
			break;
		case "multiple-choice":
			addQuestion(new MultipleChoice(prompt));
			break;
		case "essay":
			addQuestion(new Essay(prompt));
			break;
		case "date":
			addQuestion(new Date(prompt));
			break;
		case "matching":
			addQuestion(new Matching(prompt));
			break;
		}
	}

	// Create short answer questions
	public void createQuestion(String prompt, int characterLimit) {
		addQuestion(new ShortAnswer(prompt, characterLimit));
	}

	// Changes the survey name
	public void modifySurveyName(String surveyName) {
		this.surveyName = surveyName;
	}

	// Changes the prompt of a question
	public void modifyPrompt(int num, String prompt) {
		getQuestion(num).modifyPrompt(prompt);
	}

	// Changes a choice of a multiple choice question
	public void modifyChoice(int num, String choice, int index) {
		if (getQuestion(num) instanceof MultipleChoice) {
			((MultipleChoice) getQuestion(num)).modifyChoice(choice, index);
		}
	}

	// Changes a choice of a matching question
	public void modifyChoice(int num, String choice, int index, int col) {
		if (getQuestions().get(num) instanceof Matching) {
			if (col == 1) {
				((Matching) getQuestion(num)).modifyListOneChoice(choice, index);
			} else if (col == 2) {
				((Matching) getQuestion(num)).modifyListTwoChoice(choice, index);
			}
		}
	}

	// Set answer count of question
	public void setAnswerCount(int num, int answerCount) {
		getQuestion(num).setAnswerCount(answerCount);
	}

	// Getters
	public String getSurveyName() {
		return this.surveyName;
	}

	public ArrayList<Question> getQuestions() {
		return this.questions;
	}

	public Question getQuestion(int num) {
		return getQuestions().get(num);
	}

	public int getNumOfQuestions() {
		return getQuestions().size();
	}
}
