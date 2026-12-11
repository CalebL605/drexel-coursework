import Controller.SystemFactory;
import Controller.CommandProcessor;

public class Main {
    public static void main(String[] args) {
        // Check for correct number of command-line arguments
        if (args.length != 1) {
            System.out.println("Usage: java -cp out Main <input_file>");
            return;
        }

        // Check if the input file exists
        java.io.File inputFile = new java.io.File(args[0]);
        if (!inputFile.exists() || !inputFile.isFile()) {
            System.out.println("Error: The specified input file does not exist.");
            return;
        }

        // Configure the system using the configuration file
        SystemFactory factory = new SystemFactory("config.properties");

        // Create CommandProcessor object and start processing
        CommandProcessor controller = new CommandProcessor(factory.createInputReader(), factory.createOutputWriter(), 
                                                     factory.createAlphabetizer(), args[0]);
        controller.processCommands();
    }
}
