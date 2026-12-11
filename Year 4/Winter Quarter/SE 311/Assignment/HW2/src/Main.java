import Controller.MasterControl;

public class Main {
    public static void main(String[] args) {
        // Validate there are at least two arguments
        if (args.length < 2) {
            printUsage();
            return;
        }

        // Create variables
        String mode = args[0];
        String keyword = null;
        String configPath;

        // Parse command-line arguments based on the mode
        if (mode.equals("kwic-processing") || mode.equals("index-generation")) {
            if (args.length != 2) { 
                printUsage(); 
                return; 
            }
            configPath = args[1];
        } else if (mode.equals("keyword-search")) {
            if (args.length != 3) { 
                printUsage(); 
                return; 
            }
            keyword = args[1];
            configPath = args[2];
        } else {
            printUsage();
            return;
        }

        // Initialize MasterControl with the config path
        MasterControl controller = new MasterControl(configPath);

        // Check if MasterControl initialized successfully
        if (!controller.isInitialized()) {
            return;
        }

        // Execute the appropriate process based on the mode
        if (mode.equals("kwic-processing")) {
            controller.processKwic();
        } else if (mode.equals("keyword-search")) {
            controller.processKeywordSearch(keyword);
        } else if (mode.equals("index-generation")) {
            controller.processIndexGeneration();
        }
    }

    // Method to print usage instructions
    private static void printUsage() {
        System.out.println("Usage:");
        System.out.println("  java -jar hw2.jar kwic-processing <config.properties>");
        System.out.println("  java -jar hw2.jar keyword-search <keyword> <config.properties>");
        System.out.println("  java -jar hw2.jar index-generation <config.properties>");
    }
}
