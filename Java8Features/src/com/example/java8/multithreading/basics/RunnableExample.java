package com.example.java8.multithreading.basics;

public class RunnableExample implements Runnable{

	@Override
	public void run() {
		for(int i = 1; i<=5; i++) {
			System.out.print(i);
		}
		
	}
	public static void main(String[] args) {
		
		RunnableExample r1 = new RunnableExample(); // created one runnable object
		
		Thread t1 = new Thread(r1, "Thread - 1"); //pass same object to two different threads
		Thread t2 = new Thread(r1, "Thread - 2");
		t1.start();
		t2.start();

	}

}
/* shared data
 * Current example is safe because both threads only read the loop's local variable i.
 * But imagine both threads update the same employee salary or shared counter. That can cause a race condition.
 * */
