package com.example.java8.arrays;
//Exercise 30 – Add two matrices
public class Add2Matrices30 {

	public static void main(String[] args) {

		int[][] matrix1 = {
			    {10, 20, 30},
			    {40, 50, 60}
			};

		int[][] matrix2 = {
		    {1, 2, 3},
		    {4, 5, 6}
		};

		/*
		 * Expected output:
			11 22 33
			44 55 66
		 */
		if (matrix1.length == matrix2.length &&
			    matrix1[0].length == matrix2[0].length) {
			int result[][] = new int[matrix1.length][matrix1[0].length];
			
			for(int i=0; i<matrix1.length; i++) {
				for(int j=0; j<matrix1[i].length; j++) {
					result[i][j] = matrix1[i][j] + matrix2[i][j];
				}
			}
			
			for(int i=0; i<result.length; i++) {
				for(int j=0; j<result[i].length; j++) {
					System.out.print(result[i][j] + " ");
				}
				System.out.println();
			}
		}else {
			System.out.println("Matrices cannot be added. Dimensions must match.");
		}
	}

}
