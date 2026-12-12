package com.example.playwright.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SuppressedExceptionTest {
	@Test
    public void verifySuppressedException() {

        AssertionError originalException =
            new AssertionError("Original test failure");

        RuntimeException cleanupException =
            new RuntimeException("Browser cleanup failed");

        // Attach cleanup failure to original failure
        originalException.addSuppressed(cleanupException);

        System.out.println("Primary exception:");
        System.out.println(originalException.getMessage());

        System.out.println("\nSuppressed exceptions:");

        for (Throwable exception :
                originalException.getSuppressed()) {

            System.out.println(exception.getMessage());
        }

        // Verify original exception is preserved
        Assert.assertEquals(
            originalException.getMessage(),
            "Original test failure"
        );

        // Verify cleanup exception is suppressed
        Assert.assertEquals(
            originalException.getSuppressed().length,
            1
        );

        Assert.assertEquals(
            originalException.getSuppressed()[0].getMessage(),
            "Browser cleanup failed"
        );
    }
}
