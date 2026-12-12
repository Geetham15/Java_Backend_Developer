package com.example.playwright.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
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

	@Parameters("browser")
	@BeforeMethod
	public void setUp(@Optional("webkit") String browserName) {

		logger.info("Initializing Playwright");

		try {
			playwright = Playwright.create();

			// String browserName = ConfigReader.getRequiredProperty("browser");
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
		} catch (RuntimeException e) {
			logger.error("Browser initialization failed", e);
			closePlaywrightResources();
			throw e;
		}
	}

	private Throwable closePlaywrightResources() {

	    Throwable cleanupException = null;

	    // Close BrowserContext
	    if (context != null) {
	        try {
	            context.close();
	            logger.info("Browser context closed");

	        } catch (Exception e) {
	            logger.error("Failed to close browser context", e);
	            cleanupException = e;

	        } finally {
	            context = null;
	        }
	    }

	    // Close Browser
	    if (browser != null) {
	        try {
	            browser.close();
	            logger.info("Browser closed");

	        } catch (Exception e) {
	            logger.error("Failed to close browser", e);

	            if (cleanupException == null) {
	                cleanupException = e;
	            } else {
	                cleanupException.addSuppressed(e);
	            }

	        } finally {
	            browser = null;
	        }
	    }

	    // Close Playwright
	    if (playwright != null) {
	        try {
	            playwright.close();
	            logger.info("Playwright closed");

	        } catch (Exception e) {
	            logger.error("Failed to close Playwright", e);

	            if (cleanupException == null) {
	                cleanupException = e;
	            } else {
	                cleanupException.addSuppressed(e);
	            }

	        } finally {
	            playwright = null;
	        }
	    }

	    page = null;

	    return cleanupException;
	}

	@AfterMethod
	public void tearDown(ITestResult result) {

	    Throwable cleanupException = null;

	    try {

	        if (result.getStatus() == ITestResult.SUCCESS) {
	            logger.info("Test passed: {}", result.getName());

	        } else if (result.getStatus() == ITestResult.FAILURE) {

	            logger.error("Test failed: {}", result.getName());

	            if (page != null) {
	                try {
	                    Path screenshotPath =
	                        ScreenshotUtil.captureScreenshot(
	                            page, result.getName());

	                    logger.info("Failure screenshot saved: {}",
	                        screenshotPath.toAbsolutePath());

	                } catch (Exception e) {
	                    logger.error("Unable to capture failure screenshot", e);
	                }
	            }

	        } else if (result.getStatus() == ITestResult.SKIP) {
	            logger.warn("Test skipped: {}", result.getName());
	        }

	    } finally {
	        cleanupException = closePlaywrightResources();
	    }

	    // Preserve the original test failure
	    Throwable originalException = result.getThrowable();

	    if (cleanupException != null) {

	        if (originalException != null) {

	            originalException.addSuppressed(cleanupException);

	            logger.error(
	                "Cleanup exception attached to original test failure",
	                originalException
	            );

	        } else {

	            // Cleanup failed even though the test itself passed.
	            throw new RuntimeException(
	                "Test cleanup failed", cleanupException);
	        }
	    }
	}
}
