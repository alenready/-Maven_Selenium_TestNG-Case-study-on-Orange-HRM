package org.ictkerala.util;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	    private Properties prop;

	    public ConfigReader() {
	        prop = new Properties();
	        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
	            // Load properties file from resources
	            prop.load(fis);
	        } catch (IOException e) {
	            throw new RuntimeException("Failed to load config.properties", e);
	        }
	    }

	    public String getUrl() {
	        return prop.getProperty("url");
	    }
	}



