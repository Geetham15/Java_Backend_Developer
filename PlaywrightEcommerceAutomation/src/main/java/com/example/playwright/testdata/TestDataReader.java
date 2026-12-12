package com.example.playwright.testdata;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TestDataReader {

	private static final Properties properties = new Properties();
	
	static {
		try(InputStream input = TestDataReader.class
							.getClassLoader()
							.getResourceAsStream("testdata/login-data.properties")) {
			
			if(input == null) {
				throw new RuntimeException("login-data.properties not found");
			}
			properties.load(input);
			
		} catch(IOException e) {
			throw new RuntimeException("Unable to load login test data", e);
		}
	}
	
	 public static String getTestData(String key) {

	        String value = properties.getProperty(key);

	        if (value == null || value.trim().isEmpty()) {
	            throw new IllegalStateException(
	                "Test data is missing: " + key
	            );
	        }

	        return value.trim();
	    }
	 
}
