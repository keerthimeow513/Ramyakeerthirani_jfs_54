package com.java.dsa;

public class MultiDiminsional {

	public static void main(String[] args) {
		int arr[][]= {{12,45,67},{78,90,65,78,80},{23,67,88}};//,matrics
		int arr[][]= {{12,45},{78,90,65,78},{23,67}}; //error cause of no 3rd element
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)// for every iteration of i, j is initailzed to zero
			{
				
			 System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}

	}

}
