package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 20: Find pairs whose sum equals a target
/**Expected Output
	Pairs:
	2 + 7 = 9
	3 + 6 = 9
	Hints:
		1. Outer loop selects the first number.
		2. Inner loop starts from i + 1.
		3. Check whether numbers[i] + numbers[j] == target.
		4. Print both numbers when the condition is true.
*/
public class FindPairsSumEqualsTarget20 {

	public static void main(String[] args) {
		
		int[] numbers = {2, 7, 11, 15, 3, 6};
		int target = 9;

		//Approach 1
		System.out.println("Approach 1");
		System.out.println("Pairs: ");
		for(int i=0; i<numbers.length;i++) {
			for(int j=i+1; j<numbers.length; j++) {
				
				int sum = numbers[i] + numbers[j];
				if(sum == target) {
					System.out.println(numbers[i] + " + " + numbers[j] + " = "+ target);
				}
			}
		}
		/*
		 * Starting j at i + 1 prevents comparing an element with itself.
			It also avoids printing the same pair twice in reverse order.
			Time complexity: O(n²).
			Extra space complexity: O(1).
		 */
		//Approach 2 - Two pointer approach - best
		//sort the array first
		System.out.println("Approach 2 - Two pointer approach");
		Arrays.sort(numbers);
		System.out.println("Sorted array: " + Arrays.toString(numbers));
		int left = 0;
		int right = numbers.length - 1;
		
		while(left<right) {
			int sum = numbers[left] + numbers[right];
			
			if(sum == target) {
				System.out.println(numbers[left] + " + " + numbers[right] + " = " + target);
				left++;
				right--;
			}else if(sum < target) {
				left++;
			}else {
				right--;
			}
		}
		/*
		 * This approach takes O(n log n) time including sorting, followed by O(n) for the two-pointer traversal.
		 */
	}

}
