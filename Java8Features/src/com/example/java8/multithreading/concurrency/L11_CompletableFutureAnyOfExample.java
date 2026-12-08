package com.example.java8.multithreading.concurrency;

import java.util.concurrent.CompletableFuture;

public class L11_CompletableFutureAnyOfExample {

	public static void main(String[] args) {
		CompletableFuture<String> service1 =
			    CompletableFuture.supplyAsync(() -> "Response from Service 1");

			CompletableFuture<String> service2 =
			    CompletableFuture.supplyAsync(() -> "Response from Service 2");

			CompletableFuture<String> service3 =
			    CompletableFuture.supplyAsync(() -> "Response from Service 3");

			CompletableFuture<Object> firstResult =
			    CompletableFuture.anyOf(service1, service2, service3);

			System.out.println(firstResult.join());

	}

}
