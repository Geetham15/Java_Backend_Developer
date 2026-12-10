package com.example.java8.multithreading.concurrency.utilities;

/*
 Let's build a practical Producer-Consumer example using wait() and notifyAll().

	Imagine an Employee Management System:
	- The producer receives employee records and places them into a shared data slot.
	- The consumer waits until an employee record is available.
	- Once the consumer processes the record, it notifies the producer that the slot is available again.
	We will use a single shared slot to keep the example simple.
 */
//Use BlockingQueue instead of wait() and notify()
public class L9_ProducerConsumerWaitNotifyExample {

	private static final Object lock = new Object();

	private static String employee;

	private static boolean dataAvailable = false;

	public static void main(String[] args) {

		// Consumer
		Thread consumer = new Thread(() -> {

			for (int i = 1; i <= 3; i++) {
				synchronized (lock) {
					try {
						while (!dataAvailable) {
							System.out.println("dataAvailable in consumer: " + dataAvailable);//false
							lock.wait();
						}
						System.out.println("dataAvailable in consumer outside while: " + dataAvailable);//true
						System.out.println("Consumer processing: " + employee);
						
						employee = null;
						dataAvailable = false;

						lock.notifyAll();
						System.out.println("Notify Producer");
						
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
						return;
					}
				}
			}
		}, "Consumer");

		// Producer
		Thread producer = new Thread(() -> {

			String[] employees = { "David", "John", "Mary" };

			for (String name : employees) {

				synchronized (lock) {
					try {
						//checks condition again after waking up
						while (dataAvailable) { //true goes to wait
							System.out.println("dataAvailable in producer: " + dataAvailable);
							lock.wait();
						} 
						System.out.println("dataAvailable in producer outside while: " + dataAvailable);//false
						employee = name;
						dataAvailable = true;

						System.out.println("Producer added: " + employee);

						lock.notifyAll(); //notify consumer
						System.out.println("Notify consumer");

					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
						return;
					}
				}
			}
		}, "Producer");

		consumer.start();
		producer.start();

	}

}
/*
Understand the execution
-----------------------
Producer
1. Checks whether the shared slot is empty.
2. Adds an employee name.
3. Sets dataAvailable = true.
4. Calls notifyAll() to wake the consumer.

Consumer
1. Checks whether employee data is available.
2. If not, calls wait() and releases the monitor.
3. When notified, reacquires the monitor.
4. Processes the employee.
5. Sets dataAvailable = false.
6. Calls notifyAll() to wake the producer.
The while loops ensure that both threads recheck the condition after waking up.

3. Expected output
The exact thread scheduling may vary, but the processing order will be:
Producer added: David
Consumer processing: David
Producer added: John
Consumer processing: John
Producer added: Mary
Consumer processing: Mary
*/