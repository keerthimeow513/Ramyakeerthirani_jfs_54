package com.java.dsa;

import java.util.Arrays;

public class Array1Dsa {
	public static void main(String[] args) {	
int arr[]= {1,8,3,9,2,47};
int newarr1[]=new int[arr.length+1];
int position=3;
int element=88;
//up to postion -->3 &9
for(int i=0;i<position;i++)
{
	 newarr1[i]=arr[i];
}
//insert element at certain position
newarr1[position]=element;
for(int i=position;i<arr.length;i++)
{
	newarr1[i+1]=arr[i];//i=postion
}
System.out.println(Arrays.toString(arr));
System.out.println(Arrays.toString(newarr1));
}
}
