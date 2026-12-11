package Controller;

import java.util.*;
import java.io.FileInputStream;
import java.io.IOException;

public class OptionReader {
	// Attributes
    private static HashMap<String, String> userOptions = new HashMap<>();
	private static KWICObjectLoader kwicObjLoader = new KWICObjectLoader();
	
	// ============================================= Methods ============================================= //

	// Method to read options from the config.properties file
	public static void readOptions(String configPath) {
		// Read properties from the config file
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(configPath)) {
            props.load(fis);
			// Populate userOptions map with properties from the config file
            for (String key : props.stringPropertyNames()) {
                userOptions.put(key, props.getProperty(key));
            }
        } catch (IOException e) {
			// Handle errors in reading the config file
            System.out.println("Error: Unable to read config file at " + configPath);
            e.printStackTrace();
        }
	}

	// Method to validate user options
	public static boolean validateOptions() {
		// Validate that userOptions is not empty
		if (userOptions.isEmpty()) {
			System.out.println("Error: No options found in config file.");
			return false;
		}

		// Validate that I/O object mappings are not missing
		if (userOptions.containsKey("TxtInputObj") == false ||
			userOptions.containsKey("CSVInputObj") == false ||
			userOptions.containsKey("TxtOutputObj") == false ||
			userOptions.containsKey("ConsoleOutputObj") == false) {
				System.out.println("Error: One or more I/O object mapping keys are missing in config file.");
				return false;
		}

		// Validate Input option
		if (!userOptions.containsKey("Input")) {
			System.out.println("Error: \"Input\" key is missing in config file.");
			return false;
		}
		String inputOption = getString("Input");
		if (!inputOption.equals("TxtInputObj") && !inputOption.equals("CSVInputObj")) {
			System.out.println("Error: \"Input\" option is invalid in config file.");
			return false;
		}

		// Validate Output option
		if (!userOptions.containsKey("Output")) {
			System.out.println("Error: \"Output\" key is missing in config file.");
			return false;
		}
		String outputOption = getString("Output");
		if (!outputOption.equals("TxtOutputObj") && !outputOption.equals("ConsoleOutputObj")) {
			System.out.println("Error: \"Output\" option is invalid in config file.");
			return false;
		}

		// Validate input file key exist
		if (!userOptions.containsKey("InputFileName")) {
			System.out.println("Error: \"InputFileName\" key is missing in config file.");
			return false;
		}

		// Validate output file key exist if TxtOutputObj is selected
		if (outputOption.equals("TxtOutputObj") && !userOptions.containsKey("OutputFileName")) {
			System.out.println("Error: \"OutputFileName\" key is missing in config file.");
			return false;
		}

		// Deafult the Alphabetizer object mappings if missing
		if (!userOptions.containsKey("Ascending")) {
			userOptions.put("Ascending", "Alphabetizer.AscendingAlphabetizer");
		}
		if (!userOptions.containsKey("Descending")) {
			userOptions.put("Descending", "Alphabetizer.DescendingAlphabetizer");
		}

		// Validate Order option
		if (!userOptions.containsKey("Order")) {
			System.out.println("Error: \"Order\" key is missing in config file.");
			return false;
		}
		String orderOption = getString("Order");
		if (!orderOption.equals("Ascending") && !orderOption.equals("Descending")) {
			System.out.println("Error: \"Order\" option is invalid in config file.");
			return false;
		}

		// Validate IgnoreCase option
		if (!userOptions.containsKey("IgnoreCase")) {
			// If missing, set to "yes" by default
			userOptions.put("IgnoreCase", "yes");
		} else {
			// If exists, validate its value
			String ignoreCaseOption = getString("IgnoreCase").toLowerCase();
			if (!ignoreCaseOption.equals("yes") && !ignoreCaseOption.equals("no")) {
				System.out.println("Error: \"IgnoreCase\" option is invalid in config file.");
				return false;
			}
		}

		// Validate WordFiltering option
		if (!userOptions.containsKey("WordFiltering")) {
			System.out.println("Error: \"WordFiltering\" key is missing in config file.");
			return false;
		}
		String wordFilteringOption = getString("WordFiltering").toLowerCase();
		if (!wordFilteringOption.equals("yes") && !wordFilteringOption.equals("no")) {
			System.out.println("Error: \"WordFiltering\" option is invalid in config file.");
			return false;
		}

		// Validate TrivialWords option exists if WordFiltering is yes
		if (wordFilteringOption.equals("yes")) {
			if (!userOptions.containsKey("TrivialWords")) {
				System.out.println("Error: \"TrivialWords\" key is missing in config file.");
				return false;
			}
		}

		return true;
	}
	
	// Resolve a key to its actual class name (handles mappings)
    private static String resolveClassName(String keyStr) {
        if (!userOptions.containsKey(keyStr)) return null;
        String value = userOptions.get(keyStr);
        // If the value is another key in the config (like "TxtInputObj"), resolve it
        if (userOptions.containsKey(value)) {
            return userOptions.get(value);
        }
        // Otherwise return the value as-is (it's already a class name)
        return value;
    }
    
    // Load an object without constructor parameters based on a key
    public static Object getObjectFromKey(String keyStr) { 
		// Resolve the class name from the key
        String className = resolveClassName(keyStr);
		// Handle case where key is not found
        if (className == null || className.isEmpty()) {
            System.out.println("Error: Key '" + keyStr + "' not found in config");
            return null;
        }
		// Load the object
        return getObjectFromStr(className);
    }

    // Load an object with constructor parameters based on a key
    public static Object getObjectFromKey(String keyStr, Class<?>[] paramTypes, Object[] paramValues) { 
		// Resolve the class name from the key
        String className = resolveClassName(keyStr);
		// Handle case where key is not found
        if (className == null || className.isEmpty()) {
            System.out.println("Error: Key '" + keyStr + "' not found in config");
            return null;
        }
		// Load the object with parameters
        return getObjectFromStr(className, paramTypes, paramValues);
    }
	
	// Method to load an object given its class name
	public static Object getObjectFromStr(String objStr) {
		return kwicObjLoader.loadObject(objStr);
	}

	// Method to load an object given its class name and parameter types and values
	public static Object getObjectFromStr(String objStr, Class<?>[] paramTypes, Object[] paramValues) {
        return kwicObjLoader.loadObject(objStr, paramTypes, paramValues);
    }
	
	// Method to get a string value based on a key
	public static String getString(String keyStr) {
		if (userOptions.containsKey(keyStr)) {			
			return userOptions.get(keyStr);			
		}
		return null;
	}

	// Method to get a boolean value based on yes/no string in the config
	public static boolean getBoolean(String keyStr) {
		String valueStr = getString(keyStr).toLowerCase();
		return valueStr.equals("yes");
	}

	// Method to get trivial words from the config file
	public static Set<String> getTrivialWords(String keyStr) {
		// Initialize an empty set to store trivial words
		Set<String> trivialWords = new HashSet<>();
		String trivialWordsString = getString(keyStr).trim();

		// Return empty set if no trivial words are specified
		if (trivialWordsString.isEmpty()) {
			return trivialWords;
		}

		// Split the string by commas and add each word to the set
		String[] trivialWordsArray = trivialWordsString.split(",");

		// Trim whitespace and add to the set
		for (String word : trivialWordsArray) {
			if (!word.trim().isEmpty()) {
				trivialWords.add(word.trim().toLowerCase());
			}
		}

		// Return the set of trivial words
		return trivialWords;
	}
}
