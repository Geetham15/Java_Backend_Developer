package com.example.java8.arrays;
//Exercise 26 – Two-dimensional array traversal
/*Your task: Print all elements using nested for loops.

	Hint:
	- Outer loop → rows
	- Inner loop → columns
 */
public class TwoDimensionalArrayTraversal26 {

	public static void main(String[] args) {
		
		int[][] matrix = {
			    {10, 20, 30},
			    {40, 50, 60},
			    {70, 80, 90}
			};

		for(int i=0;i<matrix.length;i++) { //matrix.length -> number of rows
			for(int j=0; j<matrix[i].length; j++) { //matrix[i].length -> number of columns in row i
				System.out.print(matrix[i][j]+ " ");
			}
			System.out.println();
		}
	}

}
