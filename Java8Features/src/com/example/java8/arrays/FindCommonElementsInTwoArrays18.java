package com.example.java8.arrays;
//Exercise 18: Find common elements in two arrays
/*
 * Expected output:
	Common elements:
	30
	40
	50
	
	Hints:
	1. Use an outer loop to traverse arr1.
	2. Use an inner loop to traverse arr2.
	3. Compare the elements.
	4. Print the matching elements.
 */
public class FindCommonElementsInTwoArrays18 {

	public static void main(String[] args) {
		
		int[] arr1 = {10, 20, 30, 40, 50};
		int[] arr2 = {30, 40, 50, 60, 70};
		
		for(int i=0; i<arr1.length; i++) {
			
			for(int j=0; j<arr2.length; j++) {
				
				if(arr2[j] == arr1[i]) {
					System.out.println(arr2[j]);
				}
			}
		}

	}

}

/*
Time complexity: O(n × m)
Extra space complexity: O(1)
*/