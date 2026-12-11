import java.util.HashMap;
import java.util.Map;

public class University {

	private final HashMap<String, Student> students;

	public University() {
		students = new HashMap<>();
	}

	public Map<String, Student> getStudents() {
		return students;
	}

	public void addStudent(String quickId, String name) {
		students.put(quickId, new Student(name));
	}

	public void enrollStudent(String quickId, String courseName) {
		students.get(quickId).enroll(courseName);
	}

	public void unenroll(String quickId, String courseName) {
		students.get(quickId).unenroll(courseName);
	}

	public boolean studentExistsByQuickID(String quickId) {
		if (students.get(quickId) != null) {
			return true;
		} else {
			return false;
		}
	}

	public boolean isStudentEnrolledIn(String quickId, String courseName) {
		Student student = students.get(quickId);
		boolean isEnrolled = student.isEnrolledIn(courseName);
		return isEnrolled;
	}
}
