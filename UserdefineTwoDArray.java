package com.codegnan.Array;

import java.util.Scanner;

public class UserdefineTwoDArray {

	public static void main(String[] args) {
		Scanner ob=new Scanner(System.in);
		System.out.println("Enter no.of rows");
		int rows=ob.nextInt();
		System.out.println("Enter no.of Columns");
		int columns=ob.nextInt();
		int[][] arr=new int[rows][columns];
		System.out.println("Enter Elements in to the Array");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<columns;j++) {
				System.out.println("Elements [" + i + "][" + j + "]: ");
				arr[i][j]=ob.nextInt();
			}
		}
		for(int[] row:arr) {
			for(int x:row) {
				System.out.print(x+" ");
			}
			System.out.println();
		}
		ob.close();
		}

}
//Sum of elements in 2d array
//row wise sum
//row wise product
//column wise sum
//column wise products
//add matrices
//multiply two matrices
