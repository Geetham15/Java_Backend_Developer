package com.example.java8.arrays;
//Exercise 28 – Find the sum of the secondary diagonal
public class SumOfSecondaryDiagonal28 {

	public static void main(String[] args) {
		
		int[][] matrix = {
			    {10, 20, 30},
			    {40, 50, 60},
			    {70, 80, 90}
			};
		//Expected output: Secondary diagonal sum: 150
		// 30 + 50 + 70 = 150
		/*
		 *        	j=0  j=1  j=2
			i=0     10   20   30
			i=1     40   50   60
			i=2     70   80   90
			
			The secondary diagonal elements are:
			- matrix[0][2] = 30
			- matrix[1][1] = 50
			- matrix[2][0] = 70
			
			Identify the index pattern
			i (row)	j (column)	i + j
			0			2		2
			1			1		2
			2			0		2
			
			i + j == matrix.length - 1
		 */
		int sum = 0; 
		for(int i = 0; i<matrix.length; i++) {
			for(int j = 0; j < matrix[i].length; j++) {
				if(i+j == matrix.length - 1) { //check column index
					sum += matrix[i][j];
				}
			}
		}
		System.out.println("Secondary diagonal sum: " + sum);
		
		//Best Approach with one loop - improved way
		int secondaryDiagonalSum=0;
		for(int i=0; i<matrix.length;i++) {
			//secondary diagonal column index is always: matrix.length-1-i
			secondaryDiagonalSum += matrix[i][matrix.length-1-i];
		}
		System.out.println("Secondary diagonal sum: " + secondaryDiagonalSum);
	}

}
