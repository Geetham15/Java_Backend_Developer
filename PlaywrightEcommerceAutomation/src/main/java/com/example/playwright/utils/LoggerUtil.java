package com.example.playwright.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtil {
	
	public static Logger getLogger(Class<?> clazz) {
		// LogManager - creates or retrieves a logger associated with the specified class.
		return LogManager.getLogger(clazz);
	}

}
