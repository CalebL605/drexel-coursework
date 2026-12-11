package Controller;

import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class SystemConfig {
    // Attributes
    private Properties properties;

    // Constructor
    public SystemConfig(String configFilePath) {
        properties = new Properties();
        // Load properties from the configuration file
        try (FileInputStream fis = new FileInputStream(configFilePath)) {
            properties.load(fis);
        } catch (IOException e) {
            System.out.println("Error loading configuration file, using default settings.");
        }
    }

    // ================================================ Methods ================================================ //

    // Gets the input type from configuration
    public String getInputType() {
        return properties.getProperty("input.type", "text").trim().toLowerCase();
    }

    // Gets the output type from configuration
    public String getOutputType() {
        return properties.getProperty("output.type", "console").trim().toLowerCase();
    }

    // Gets the alphabetizer order from configuration
    public String getAlphabetizerOrder() {
        return properties.getProperty("alphabetizer.order", "ascending").trim().toLowerCase();
    }

    // Gets whether case is ignored in alphabetization from configuration
    public boolean isAlphabetizerIgnoreCase() {
        return Boolean.parseBoolean(properties.getProperty("alphabetizer.ignorecase", "true"));
    }

    // Gets whether index filtering is enabled or not for stop words from configuration
    public boolean isIndexFilterEnabled() {
        return Boolean.parseBoolean(properties.getProperty("index.filter", "false"));
    }

    // Gets the stop words from configuration
    public String getStopWords() {
        return properties.getProperty("index.stopwords", "").trim().toLowerCase();
    }
}
