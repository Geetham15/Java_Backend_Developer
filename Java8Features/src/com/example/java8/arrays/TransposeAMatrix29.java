package com.example.java8.arrays;

import java.util.Arrays;

//Exercise 29 – Transpose a matrix
// Transpose means converting a rows into columns and columns into rows.
public class TransposeAMatrix29 {

	public static void main(String[] args) {
		
		int[][] matrix = {
			    {10, 20, 30},
			    {40, 50, 60},
			    {70, 80, 90}
			};
		/*
		 * Expected output: 
		 * 	10  40  70
			20  50  80
			30  60  90
		 */

		/*
		 * Hint
		 * use 2 loops
		 * transpose[j][i] = matrix[i][j];
		 */
		//Create array with reversed dimension
		int[][] transpose =  new int[matrix[0].length][matrix.length];
		
		for(int i=0 ; i<matrix.length; i++) {
			for(int j=0; j<matrix[i].length; j++) { // reads by row
				transpose[j][i] = matrix[i][j]; // writes by column
			}
		}
		//System.out.println(Arrays.toString(transpose));
		
		for(int i=0 ; i<transpose.length; i++) {
			for(int j=0; j<transpose[i].length; j++) {
				System.out.print(transpose[i][j] + " ");
			}
			System.out.println();
		}
	}

}
