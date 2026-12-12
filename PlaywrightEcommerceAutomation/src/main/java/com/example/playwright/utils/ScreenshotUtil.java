package com.example.playwright.utils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.microsoft.playwright.Page;

public class ScreenshotUtil {

	public static Path captureScreenshot(Page page, String testName) {

		try {
			// Create screenshot folder
			Path screenshotFolder = Paths.get("target", "screenshots");
			
			Files.createDirectories(screenshotFolder);
			
			//Generate unique filename
			String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
			
			String safeTestName = testName.replaceAll("[^a-zA-Z0-9-_]", "_");
			
			Path screenshotPath = screenshotFolder.resolve(safeTestName + "_" + timestamp + ".png");
			
			// Capture screenshot
			page.screenshot(
					new Page.ScreenshotOptions().setPath(screenshotPath).setFullPage(true));
			
			System.out.println("Screenshot save: " + screenshotPath.toAbsolutePath());
			
			return screenshotPath;
			
		} catch (Exception e) {
			throw new RuntimeException("Failed to capture screenshot", e);
		}
	}
}
