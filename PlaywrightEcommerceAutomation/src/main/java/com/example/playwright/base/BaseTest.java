package com.example.playwright.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.ITestResult;

import com.example.playwright.utils.ConfigReader;
import com.example.playwright.utils.ScreenshotUtil;
import com.microsoft.playwright.*;



public class BaseTest {

	protected Playwright playwright;
	protected Browser browser;
	protected BrowserContext context;
	protected Page page;

	@BeforeMethod
	public void setUp() {
		
		playwright = Playwright.create();

	    String browserName = ConfigReader.getRequiredProperty("browser");
	    boolean headless = Boolean.parseBoolean(
	        ConfigReader.getRequiredProperty("headless")
	    );

	    BrowserType.LaunchOptions options =
	        new BrowserType.LaunchOptions().setHeadless(headless);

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
	            throw new IllegalArgumentException(
	                "Unsupported browser: " + browserName
	            );
	    }

	    context = browser.newContext();
	    page = context.newPage();
	}

	@AfterMethod
	public void tearDown(ITestResult result) { //provides information about test execution

		if(result.getStatus() == ITestResult.FAILURE) {
			
			System.out.println("Test failed: " + result.getName()); //returns test method name
			
			if(page != null) {
				ScreenshotUtil.captureScreenshot(page, result.getName());
			}
		}
		
		if (context != null) {
			context.clock();
		}
		if (browser != null) {
			browser.close();
		}

		if (playwright != null) {
			playwright.close();
		}
	}

}
