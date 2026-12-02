package com.example.java8.arrays;
//Exercise 27 – Sum of diagonal elements
public class SumOfDiagonalElements27 {

	public static void main(String[] args) {
		
		int[][] matrix = {
			    {10, 20, 30},
			    {40, 50, 60},
			    {70, 80, 90}
			};
		//Expected output: Primary diagonal sum: 150
		//10+50+90=150
		int sum = 0;
		for(int i=0; i< matrix.length; i++) {
			
			for(int j=0; j<matrix[i].length; j++) {
				
				if(i==j) {
					sum += matrix[i][j];
				}
			}
		}
		System.out.println("Primary diagonal sum: " + sum);
		
		//Best Approach here: No need of two loops
		int primaryDiagonalSum = 0;
		for(int i=0;i<matrix.length;i++) {
			primaryDiagonalSum += matrix[i][i];
		}
		System.out.println("Primary diagonal sum: " + primaryDiagonalSum);
		/*
		 * Why does this work?

			Because the primary diagonal always has matching row and column indexes.
			- Time complexity: O(n)
			- Space complexity: O(1)
		 */
	}

}
