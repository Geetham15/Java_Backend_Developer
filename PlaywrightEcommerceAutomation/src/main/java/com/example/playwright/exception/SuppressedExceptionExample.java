package com.example.playwright.exception;

//Preserve original test failure
public class SuppressedExceptionExample {

	public static void main(String[] args) {
		try {

			try {
				throw new AssertionError("Original test failure: Checkout validation failed");

			} catch (AssertionError originalException) {

				try {
					throw new RuntimeException("Secondary failure: Browser cleanup failed");

				} catch (RuntimeException cleanupException) {
					// to attach a secondary exception to the original exception
					originalException.addSuppressed(cleanupException);
				}

				throw originalException;
			}

		} catch (AssertionError e) {

			System.out.println("Primary exception:");
			System.out.println(e.getMessage());

			System.out.println("\nSuppressed exceptions:");

			for (Throwable suppressed : e.getSuppressed()) {
				System.out.println(suppressed.getMessage());
			}
		}
	}

}
