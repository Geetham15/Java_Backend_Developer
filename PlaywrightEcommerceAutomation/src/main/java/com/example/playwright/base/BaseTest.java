package com.example.playwright.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.ITestResult;

import com.example.playwright.utils.ConfigReader;
import com.example.playwright.utils.ScreenshotUtil;
import com.microsoft.playwright.*;

import java.nio.file.Path;

import org.apache.logging.log4j.Logger;
import com.example.playwright.utils.LoggerUtil;

public class BaseTest {

	private static final Logger logger = LoggerUtil.getLogger(BaseTest.class);

	protected Playwright playwright;
	protected Browser browser;
	protected BrowserContext context;
	protected Page page;

	@BeforeMethod
	public void setUp() {

		logger.info("Initializing Playwright");

		playwright = Playwright.create();

		String browserName = ConfigReader.getRequiredProperty("browser");
		boolean headless = Boolean.parseBoolean(ConfigReader.getRequiredProperty("headless"));

		logger.info("Launching browser: {}", browserName);

		BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(headless);

		switch (browserName.toLowerCase()) {

		case "chromium":
			browser = playwright.chromium().launch(options);
			break;

		case "firefox":
			browser = playwright.firefox().launch(options);
			break;

		case "webkit":
			browser = playwright.webkit().launch(options);
			break;

		default:
			throw new IllegalArgumentException("Unsupported browser: " + browserName);
		}

		context = browser.newContext();
		page = context.newPage();

		logger.info("Browser initialized successfully");
	}

	@AfterMethod
	public void tearDown(ITestResult result) {

		if (result.getStatus() == ITestResult.SUCCESS) {

			logger.info("Test passed: {}", result.getName());

		} else if (result.getStatus() == ITestResult.FAILURE) {

			logger.error("Test failed: {}", result.getName());

			if (page != null) {
				try {
					Path screenshotPath = ScreenshotUtil.captureScreenshot(page, result.getName());

					logger.info("Failure screenshot saved: {}", screenshotPath.toAbsolutePath());

				} catch (Exception e) {
					logger.error("Unable to capture failure screenshot", e);
				}
			}

		} else if (result.getStatus() == ITestResult.SKIP) {

			logger.warn("Test skipped: {}", result.getName());
		}

		if (context != null) {
			context.close();
			logger.info("Browser context closed");
		}

		if (browser != null) {
			browser.close();
			logger.info("Browser closed");
		}

		if (playwright != null) {
			playwright.close();
			logger.info("Playwright closed");
		}
	}

}
