package com.example.java8.jvm;

import java.util.ArrayList;
import java.util.List;
/*
 * What is happening?
1. Each iteration creates a new byte array.
2. The list keeps a reference to the latest array.
3. employees.clear() removes the previous reference.
4. Earlier arrays become eligible for garbage collection if no other references exist.
5. The JVM may reclaim their memory when needed.
	This creates allocation pressure, but the exact number and timing of GC events depend 
	on JVM configuration and runtime behaviour.
 */
/*
  
  Lesson 3: Configure GC logging in Eclipse
	Follow these steps:
	1. Open Eclipse.
	2. Open P4_GCLoggingExample.java.
	3. Right-click the class.
	4. Select Run As → Run Configurations.
	5. Select Java Application and choose your class.
	6. Open the Arguments tab.
	7. In VM arguments, enter:
	
	-Xms32m -Xmx64m -XX:+UseG1GC -Xlog:gc*
	
	
	8. Click Apply.
	9. Click Run.
	
	Lesson 4: Write GC logs to a file
	
	-Xms32m -Xmx64m -XX:+UseG1GC -Xlog:gc*:file=gc.log:time,uptime,level,tags
	After execution, look for gc.log in the working directory configured by your Eclipse Run Configuration.

	You can open it using any text editor.
 */
public class P4_GCLoggingExample {

	public static void main(String[] args) {
		List<byte[]> employees = new ArrayList<>();

        for (int i = 1; i <= 1000; i++) {

            // Allocate approximately 100 KB per iteration
            byte[] employeeData = new byte[100 * 1024];

            if (i % 100 == 0) {
                System.out.println("Created " + i + " objects");
            }

            // Keep only the latest object
            employees.clear();
            employees.add(employeeData);
        }

        System.out.println("Program completed.");

	}

}
