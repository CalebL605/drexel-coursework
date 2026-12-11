// Borrowed and edited from the Student Repo, allowed by professor

package utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Input {
	// Validate input as an int between inclusive range
	public static int readIntInRange(int start, int end) {
		String failSpeech = "\nPlease enter a valid number between " + start + " - " + end;
		// BufferedReader is better than Scanner. Prove me wrong.
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String line = "z"; // Some non-integer value to fail parsing if checks are missed
		try {
			line = br.readLine();
			while (line == null || line.length() <= 0 || !Validation.isIntBetweenInclusive(start, end, line)) {
				System.out.println(failSpeech);
				line = br.readLine();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		// noinspection ConstantConditions
		return Integer.parseInt(line);
	}

	// Created by the student
	// Validate input as int
	public static int readInt(String prompt) {
		System.out.println(prompt);

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String line = "z";
		try {
			line = br.readLine();
			while (line == null || line.length() <= 0 || !Validation.isInt(line)) {
				System.out.println("\nEnter a number");
				line = br.readLine();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		// noinspection ConstantConditions
		return Integer.parseInt(line);
	}

	// Created by the student
	// Validate input as character between inclusive range
	public static char readCharInRange(char start, char end) {
		String failSpeech = "\nPlease enter a valid letter between " + start + " - " + end;
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String line = "z";

		try {
			line = br.readLine();
			while (line == null || line.length() != 1
					|| !Validation.isCharBetweenInclusive(start, end, line.charAt(0))) {
				System.out.println(failSpeech);
				line = br.readLine();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		// noinspection ConstantConditions
		return Character.toUpperCase(line.charAt(0));
	}
}
